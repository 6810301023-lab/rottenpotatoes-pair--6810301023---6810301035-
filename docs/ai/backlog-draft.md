# Backlog draft
Drafted by: Claude (Opus 5.5) from docs/ai/backlog-prompt.txt, sent once. Not yet reviewed.

## Stories

### S1 Search movies by title
As a moviegoer
So that I can find a movie I already have in mind without scrolling the whole list
I want to search movies by part of the title
- Happy: when I type "star", every movie whose title contains "star" in any letter case is listed.
- Sad: when no title matches, I see "No movies found" and the search box keeps my text.

### S2 Read a movie's reviews
As a moviegoer
So that I can decide whether to watch a movie
I want to see the reviews other members wrote for it
- Happy: the movie page lists every review with its stars, text and nickname, newest first.
- Sad: when the movie has no reviews, I see "No reviews yet".

### S3 Write a review
As a moviegoer
So that other moviegoers can decide what to watch
I want to write a review with stars and text for a movie
- Happy: I pick 1 to 5 stars, type text and an optional nickname, and the review appears on the movie page.
- Sad: when I submit without stars or without text, the review is not saved and I see "Pick stars and write some text".
- Sad: when I leave the nickname empty, the review is shown as "Anonymous".

### S4 Add a movie by hand
As the club admin
So that members can find and review a movie the club has watched
I want to add a movie with its title, rating, release date and description
- Happy: after I save, the movie appears in the catalog.
- Sad: when a movie with the same title (in any letter case) is already in the catalog, it is not added and I see "This movie is already in the catalog".
- Sad: when the release date is before 1930, it is not added and I see "Release year must be 1930 or later".

### S5 Fill in movie details from TMDb
As the club admin
So that I do not have to type every movie's details by hand
I want to fill in a new movie's details from The Movie Database (TMDb) by its title
- Happy: I type a title, choose one of the matches TMDb returns, and the rating, release date, description and poster are filled in for me to check before saving.
- Sad: when TMDb finds no match or cannot be reached, I see "Could not get details, please type them in" and the form stays open for typing.

### S6 Remove a rude review
As the club admin
So that the club's pages stay friendly
I want to remove a review
- Happy: after I confirm, the review no longer appears on the movie page.
- Sad: when the review was already removed, I see "This review no longer exists".

### S7 Edit my own review [NOT ASKED: open question 1]
As a moviegoer
So that I can fix a mistake in what I wrote
I want to edit a review I posted
- Happy: my changed stars and text replace the old ones.
- Sad: when I clear the text, the change is not saved and I see "Write some text".

### S8 See the average stars [NOT ASKED: open question 2]
As a moviegoer
So that I can compare movies quickly
I want to see the average stars of each movie
- Happy: a movie with reviews of 4 and 5 stars shows 4.5.
- Sad: a movie with no reviews shows "No rating yet".

### S9 Filter search results by rating [NOT ASKED]
As a parent
So that I only see movies my child may watch
I want to narrow the search results to one rating
- Happy: searching "star" with PG chosen lists only PG movies whose title contains "star".
- Sad: when no movie matches both, I see "No movies found".

## Assumptions not in the intent
1. Reviews are listed newest first (S2).
2. A member may write more than one review for the same movie (S3).
3. TMDb can return several matches for one title, and the admin chooses one (S5).
4. The poster image from TMDb is shown with the movie (S5).
5. Removing a review cannot be undone (S6).

## Areas of concern
1. Moviegoer from L2 stores an email, but the intent keeps no personal data.
2. Without a login, anyone can post a review under any nickname, including another member's.
3. TMDb needs an API key, which must not be committed to the repository.
4. TMDb ratings may use labels other than G, PG, PG-13, R and NC-17, for movies from outside the US.
