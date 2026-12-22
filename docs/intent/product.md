# Intent: a movie club finds movies, reads and writes reviews, and keeps its catalog up to date
Author: 6810301023-lab and Jirattapol, for the customer proxy (a parent who runs a neighbourhood movie club, played by Claude as the instructor allowed). Status: draft.

## Problem
Club members cannot find the movie they have in mind and cannot see what other members thought of it before watching.
The club admin types every movie's details by hand, which is slow.

## Proposed outcome
A member finds a movie by part of its title, reads the other members' reviews and writes a review with stars and text.
The admin adds movies with their details filled in from an online movie database, and removes rude reviews.

## Affected users and systems
Club members (moviegoers) and the club admin. The movie catalog of Rotten Potatoes (Movie, Rating and MovieCatalog),
the reviews that members write, and The Movie Database (TMDb) as the outside source of movie details.

## Constraints
Members never log in and the site keeps no email or other personal data; a review may carry a nickname. Only the admin pages need the one admin password.
Stars are whole numbers from 1 to 5. No two movies have the same title, and no movie is released before 1930.

## Open questions
Can a member edit their own review after posting it?
Should a movie page show the average number of stars?
