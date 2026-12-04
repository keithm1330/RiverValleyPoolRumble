# PoolTimes

A Spring Boot pool app with two separate features: **RumbleGame**, a winner-stays-on tournament, and **Match Clock**, a synchronized two-player match and shot clock.

## Run it

Requirement: Java 17 or newer. The Gradle wrapper downloads and uses Gradle 8.14.6 for this project.

```bash
export ROYAL_RUMBLE_SUPERUSER_KEY="choose-a-long-private-key"
./gradlew bootRun
```

Open [http://localhost:8080/](http://localhost:8080/) for the PoolTimes landing page. RumbleGame remains available at [http://localhost:8080/rumble.html](http://localhost:8080/rumble.html). Data is stored in the local H2 database at `./data/royalrumble` and remains available after restart. The H2 console is at `/h2-console` (JDBC URL `jdbc:h2:file:./data/royalrumble`).

## Deploy with Docker on Render

The root `Dockerfile` builds with `./gradlew`, so it uses the Gradle 8.14.6 version pinned by this project instead of relying on a separate Gradle version in the image. Render can build it from the repository root. Set `ROYAL_RUMBLE_SUPERUSER_KEY` in the Render environment. To keep tournament data across deploys, attach a persistent disk mounted at `/var/data` and set `ROYAL_RUMBLE_DB_PATH=/var/data/royalrumble`; without a persistent disk, the local H2 database can be lost when the service is replaced.

## Open it on your phone

1. Connect the laptop and phone to the same Wi-Fi network.
2. Start the app with `./gradlew bootRun`.
3. On the laptop, get its Wi-Fi IP address in Terminal with `ipconfig getifaddr en0`.
4. Open `http://<laptop-ip>:8080` on the laptop and phone, replacing `<laptop-ip>` with the address from step 3 (for example, `http://192.168.1.25:8080`).

Use the laptop IP address on both devices when creating and sharing a tournament link; a `localhost` link only works on the device that created it. If macOS asks whether Java may accept incoming connections, allow it for your private network. This setup is for devices on the same local network; it does not publish the app on the internet.

## How a rumble works

- Set a tournament name, player cap, and match length in minutes.
- Players register with a name and optional profile photo. The tournament creator can use the same registration form to add a player manually.
- The creator can remove registered no-shows from the roster. During a live event they can remove a waiting player or mark an active player as a no-show and draw a replacement; past match history stays intact.
- Start with at least two players. The first pair is random; after each match, the winner stays and a random player who has not entered yet joins them.
- The match clock counts down from the configured length. Select the winner to advance the game. The last survivor is the last player standing.
- The results show the last player standing, the player with the most match wins, and the winner of the fastest recorded game.

## Pages

- `/` is the PoolTimes home for Match Clock matches, with links to the separate RumbleGame feature.
- `/match-clock.html` is the dedicated Match Clock page for creating and browsing matches.
- `/pooltimes-match.html?id=<id>` is the creator's Match Clock control screen. The creator can start the match and reset its shot clock.
- `/pooltimes-view.html?id=<id>` is a synchronized, read-only view to share with spectators.
- Match Clock API endpoints are under `/api/pooltimes/matches`. Creator-only commands, including deletion, require the private key returned at match creation; it is stored in that browser. Share the viewer link with other devices.

- `/rumble.html` is the RumbleGame landing page. It lists tournaments that are still open for registration. Hosts create tournaments from the popup form.
- `/live.html` lists tournaments in progress and refreshes the matchups automatically.
- `/tournament.html?id=<id>` is the sign-up page, with the roster, shareable registration link, and host start control.
- `/match.html?id=<id>` is the live scoring page. The host starts each match clock manually; selecting a winner animates the next challenger entering while the winner stays at the table.
- `/tv.html?id=<id>` is a read-only venue screen. It refreshes during play, animates each new match, and has a full-screen control.
- `/results.html?id=<id>` shows the winner, most match wins, and fastest game.
- `/admin.html` is the superuser dashboard for managing tournaments.

Each new tournament gets a private creator key saved in the browser that created it. The API requires that key to start a tournament or delete it after completion. Older tournaments created before creator keys were added have no recorded owner and will need to be recreated to use these creator-only controls.

The superuser page at `/admin.html` can list and delete tournaments in any state. Set `ROYAL_RUMBLE_SUPERUSER_KEY` before starting the app, then enter that same key on the admin page. The key stays in the current browser tab and is required by the admin API for every request.

The REST API is under `/api/tournaments`. The UI is served from Spring Boot's static resources.
