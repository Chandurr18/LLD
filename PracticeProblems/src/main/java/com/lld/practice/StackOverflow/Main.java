package com.lld.practice.StackOverflow;

import com.lld.practice.StackOverflow.enums.VoteType;
import com.lld.practice.StackOverflow.exception.DuplicateVoteException;
import com.lld.practice.StackOverflow.exception.QuestionNotFoundException;
import com.lld.practice.StackOverflow.model.Answer;
import com.lld.practice.StackOverflow.model.Question;
import com.lld.practice.StackOverflow.model.Tag;
import com.lld.practice.StackOverflow.model.User;
import com.lld.practice.StackOverflow.strategy.SearchStrategy;
import com.lld.practice.StackOverflow.strategy.TagSearchStrategy;
import com.lld.practice.StackOverflow.strategy.UserSearchStrategy;

import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws QuestionNotFoundException, DuplicateVoteException {
        StackOverflow app = new StackOverflow();

        User alice = app.createUser("U-1", "alice", "alice@gmail.com");
        User bob = app.createUser("U-2", "bob", "bob@gmail.com");
        User kevin = app.createUser("U-3", "kevin", "kevin@gmail.com");

        // 2. Alice posts a question
        System.out.println("--- Alice posts a question ---");
        Tag javaTag = new Tag("java");
        Tag designPatternsTag = new Tag("design-patterns");
        Set<Tag> tags = Set.of(javaTag, designPatternsTag);
        Question question = app.postQuestion("Q-1", alice, "How to implement Observer Pattern?", "Details about Observer Pattern...", tags);
        printReputations(alice, bob, kevin);

        // 3. Bob and Kevin post answers
        System.out.println("\n--- Bob and Kevin post answers ---");
        Answer bobAnswer = app.postAnswer("ANS-1", question.getId(), bob, "You can use the java.util.Observer interface.");
        Answer kevinAnswer = app.postAnswer("ANS-2", question.getId(), kevin, "A better way is to create your own Observer interface.");
        printReputations(alice, bob, kevin);

        // 4. Voting happens
        System.out.println("\n--- Voting Occurs ---");
        System.out.println("1. Alice upvotes her own question");
        System.out.println("1. Bob upvotes Kevin's answer");
        System.out.println("3. Alice downvotes Bob's answer");
        app.voteQuestion(question.getId(), alice, VoteType.UPVOTE); // Alice upvotes her own question
        app.voteAnswer(kevinAnswer.getId(), bob, VoteType.UPVOTE); // Bob upvotes Kevin's answer
        app.voteAnswer(bobAnswer.getId(), alice, VoteType.DOWNVOTE); // Alice downvotes Bob's answer
        printReputations(alice, bob, kevin);

        // 5. Alice accepts Kevin's answer
        System.out.println("\n--- Alice accepts Kevin's answer ---");
        app.acceptAnswer(question.getId(), kevinAnswer.getId());
        printReputations(alice, bob, kevin);

        // 6. Search for questions
        System.out.println("\n--- (C) Combined Search: Questions by 'Alice' with tag 'java' ---");
        List<SearchStrategy> filtersC = List.of(
                new UserSearchStrategy(alice),
                new TagSearchStrategy(javaTag)
        );
        List<Question> searchResults = app.searchQuestions(filtersC);
        searchResults.forEach(q -> System.out.println("  - Found: " + q.getTitle()));
    }

    private static void printReputations(User... users) {
        System.out.println("--- Current Reputations ---");
        for(User user : users) {
            System.out.printf("%s: %d\n", user.getName(), user.getReputation());
        }
    }
}
