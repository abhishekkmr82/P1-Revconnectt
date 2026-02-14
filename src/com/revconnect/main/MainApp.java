package com.revconnect.main;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.revconnect.model.User;
import com.revconnect.service.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        PostService postService = new PostService();
        FollowService followService = new FollowService();
        LikeService likeService = new LikeService();
        CommentService commentService = new CommentService();

        User loggedInUser = null;

        while (true) {
            try {
                System.out.println("\n===== RevConnect =====");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");

                int choice = sc.nextInt();
                sc.nextLine();

                // REGISTER
                if (choice == 1) {

                    System.out.print("Username: ");
                    String username = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    System.out.print("User Type (PERSONAL/BUSINESS/CREATOR): ");
                    String userType = sc.nextLine();

                    User user = new User();
                    user.setUsername(username);
                    user.setEmail(email);
                    user.setPassword(password);
                    user.setUserType(userType);

                    userService.register(user);
                    System.out.println("✅ Registered successfully!");

                }
                // LOGIN
                else if (choice == 2) {

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    loggedInUser = userService.login(email, password);

                    if (loggedInUser == null) {
                        System.out.println("❌ Invalid credentials!");
                        continue;
                    }

                    System.out.println("👋 Welcome " + loggedInUser.getUsername());

                    // DASHBOARD LOOP
                    while (true) {
                        try {
                            System.out.println("\n----- DASHBOARD -----");
                            System.out.println("1. Create Post");
                            System.out.println("2. View My Posts");
                            System.out.println("3. View Feed");
                            System.out.println("4. Follow User");
                            System.out.println("5. Unfollow User");
                            System.out.println("6. View Following");
                            System.out.println("7. Like Post");
                            System.out.println("8. Unlike Post");
                            System.out.println("9. View Like Count");
                            System.out.println("10. Add Comment");
                            System.out.println("11. View Comments");
                            System.out.println("12. Logout");
                            System.out.print("Choose option: ");

                            int opt = sc.nextInt();
                            sc.nextLine();

                            switch (opt) {

                                case 1:
                                    System.out.print("Post content: ");
                                    postService.createPost(sc.nextLine(), loggedInUser.getUserId());
                                    System.out.println("✅ Post created!");
                                    break;

                                case 2:
                                    postService.viewMyPosts(loggedInUser.getUserId());
                                    break;

                                case 3:
                                    postService.viewFeed(loggedInUser.getUserId());
                                    break;

                                case 4:
                                    System.out.print("User ID to follow: ");
                                    followService.follow(loggedInUser.getUserId(), sc.nextInt());
                                    break;

                                case 5:
                                    System.out.print("User ID to unfollow: ");
                                    followService.unfollow(loggedInUser.getUserId(), sc.nextInt());
                                    break;

                                case 6:
                                    followService.viewFollowing(loggedInUser.getUserId());
                                    break;

                                case 7:
                                    System.out.print("Post ID to like: ");
                                    likeService.like(sc.nextInt(), loggedInUser.getUserId());
                                    break;

                                case 8:
                                    System.out.print("Post ID to unlike: ");
                                    likeService.unlike(sc.nextInt(), loggedInUser.getUserId());
                                    break;

                                case 9:
                                    System.out.print("Post ID: ");
                                    System.out.println("👍 Likes: " +
                                            likeService.getLikes(sc.nextInt()));
                                    break;

                                case 10:
                                    System.out.print("Post ID: ");
                                    int pid = sc.nextInt();
                                    sc.nextLine();
                                    System.out.print("Comment: ");
                                    commentService.addComment(pid,
                                            loggedInUser.getUserId(),
                                            sc.nextLine());
                                    break;

                                case 11:
                                    System.out.print("Post ID: ");
                                    commentService.viewComments(sc.nextInt());
                                    break;

                                case 12:
                                    System.out.println("🚪 Logged out!");
                                    loggedInUser = null;
                                    throw new RuntimeException("LOGOUT");

                                default:
                                    System.out.println("❌ Invalid option");
                            }

                        } catch (InputMismatchException e) {
                            System.out.println("❌ Please enter a valid number.");
                            sc.nextLine();
                        } catch (IllegalArgumentException e) {
                            System.out.println("❌ " + e.getMessage());
                        } catch (RuntimeException e) {
                            if (e.getMessage().equals("LOGOUT")) break;
                            System.out.println("❌ Operation failed.");
                        } catch (Exception e) {
                            System.out.println("❌ Something went wrong. Try again.");
                        }
                    }
                }
                else if (choice == 3) {
                    System.out.println("👋 Thank you for using RevConnect!");
                    break;
                }
                else {
                    System.out.println("❌ Invalid option!");
                }

            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
            } catch (Exception e) {
                System.out.println("❌ System error. Please try again.");
            }
        }

        sc.close();
    }
}
