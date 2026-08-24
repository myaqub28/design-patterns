package strategy;

import java.util.ArrayList;

public class Team {
    private String teamName;
    private ArrayList<Player> players;
    /**
     * Creates a team
     * @param teamName the teams name
     */
    public Team(String teamName) {
        this.teamName = teamName;
        players = new ArrayList<Player>();
    }
    
    /**
     * Adds a player to the team
     * @param firstName players first name
     * @param lastName players last name
     * @param playerType plauers position
     */
    public void addTeamMember(String firstName, String lastName, PlayerType playerType) {
        if (playerType == PlayerType.GOALIE) {
            players.add(new Goalie(firstName, lastName));
        } else if (playerType == PlayerType.FORWARD) {
            players.add(new Forward(firstName, lastName));
        } else {
            players.add(new Defenceman(firstName, lastName));
        }
        }
        /**
         * Makes players at each positon make a play
         * @param playerType the player positin that should perform a  play
         */
        public void executePlay(PlayerType playerType) {
            for (Player player : players) {
                if (player.getPlayerType() == playerType) {
                    System.out.println("\n... " + player + " ...");
                    System.out.println(player.play());
                }
            }
        }
        /**
         * Gets the players on the team
         * @return the list of players on the team
         */
        public ArrayList<Player> getPlayers() {
            return players;
        }
        /**
         * Gets the teams name
         * @return the teams name
         */
        public String getName() {
            return teamName;
        }
    }