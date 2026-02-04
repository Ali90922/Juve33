

File : 

JAVA FILE OVERVIEW (Iteration 1)

main/java/com/fanfit/presentation/MainActivity.java
Purpose: Login screen + entry point navigation.
Overview: Collects email/password input, checks if a user exists via UserService, shows a welcome/error toast, and navigates to SignupActivity.

main/java/com/fanfit/presentation/SignupActivity.java
Purpose: Signup screen that creates and saves a new user profile.
Overview: Collects profile fields (name/email/password/settings), validates basic inputs (required fields, email format, password match), builds a UserProfile, saves it via UserService, then returns to MainActivity.

main/java/com/fanfit/application/AppServices.java
Purpose: App-level service wiring (simple service locator).
Overview: Lazily constructs and provides a shared UserService instance backed by the stub repository (UserRepositoryStub), so UI code doesn’t directly create persistence objects.

main/java/com/fanfit/business/UserService.java
Purpose: Business/logic layer entry point for user-related operations.
Overview: Wraps a UserRepository and exposes simple operations like register/save and find/getByEmail. This is where business rules can grow later (uniqueness, auth rules, validation, etc.).

main/java/com/fanfit/business/UserProfile.java
Purpose: Domain model for a user profile/settings.
Overview: Plain data object representing the user (name, email, timezone) and preferences (notifications, wifiOnly, timeFormat, theme). Passed between UI, service, and repository.

main/java/com/fanfit/persistence/UserRepository.java
Purpose: Persistence abstraction for user storage.
Overview: Interface defining the storage operations the app needs (save and lookup by email). Allows swapping the stub for a real DB later without changing UI/business code.

main/java/com/fanfit/persistence/UserRepositoryStub.java
Purpose: In-memory “fake database” for Iteration 1.
Overview: Implements UserRepository using a HashMap keyed by email, includes some initial seed data, supports saving and retrieving UserProfile objects without persistence.
 
