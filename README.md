# Author History
Returns an author's bio followed by their article titles.

## Setup
Requires JDK 11+ and Maven. Tested with openJDK 25.0.2 and Maven 3.10.3
git clone https://github.com/hponnuru6-beep/author-history.git
cd author-history
mvn -q compile exec:java "-Dexec.mainClass=AuthorHistory" "-Dexec.args=epaga" 

Replace 'epaga' with any author name.

## How it works
1. Gets the Author's 'about' tesxt and add it if it isnt empty or null.
2. Gets the author's aricles, one page at a time.
3. Adds each 'title' or 'story_title' if tile is empty or null. Skips the article if both are.

## Known Limitations
1. Pages are fetched one at a time.
2. Failed requests are not retried.
3. There are no automated tests.
4. Padination was checked by temporarily removing the author filter, not with a single authoe who has several pages.