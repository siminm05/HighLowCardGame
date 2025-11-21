import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class HighLowCardGame extends JFrame {
    // UI
    private JLabel roundLabel;
    private JButton nextRoundButton;
    private JLabel c11, c12, c13, c14, c15;     // player1 cards
    private JLabel c21, c22, c23, c24, c25;     // player2 cards
    private JLabel f1, f2, f3;                  // final cards (community)
    private JLabel p1Label, p2Label;
    private JLabel s1Label, s2Label;
    private JButton b1, b2;                     // check buttons
    private JRadioButton r11, r12, r13, r14, r15;
    private JRadioButton r21, r22, r23, r24, r25;

    // Game state
    private ArrayList<String> CARDS;
    private ArrayList<Integer> player1cards;
    private ArrayList<Integer> player2cards;
    private ArrayList<Character> player1suits;
    private ArrayList<Character> player2suits;
    private Random random = new Random();

    private Icon back = new ImageIcon("Cards/back.jpg");

    // Round/wins
    private int rounds = 1;
    private int win1 = 0;
    private int win2 = 0;

    public HighLowCardGame() {
        setTitle("Card Game");
        setSize(1200, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // initialize state and UI
        initDeckAndState();
        initUIComponents();

        // deal first player's hand to start the first round
        drawc1();
        // wire next round button listener and make frame visible
        setupNextRoundListener();
        setVisible(true);
    }

    private void initDeckAndState() {
        String[] names = {
                "Cards/acec.jpg", "Cards/2c.jpg", "Cards/3c.jpg", "Cards/4c.jpg",
                "Cards/5c.jpg", "Cards/6c.jpg", "Cards/7c.jpg", "Cards/8c.jpg",
                "Cards/9c.jpg", "Cards/10c.jpg", "Cards/jackc.jpg", "Cards/queenc.jpg",
                "Cards/kingc.jpg", "Cards/aces.jpg", "Cards/2s.jpg", "Cards/3s.jpg",
                "Cards/4s.jpg", "Cards/5s.jpg", "Cards/6s.jpg", "Cards/7s.jpg",
                "Cards/8s.jpg", "Cards/9s.jpg", "Cards/10s.jpg", "Cards/jacks.jpg",
                "Cards/queens.jpg", "Cards/kings.jpg", "Cards/aced.jpg", "Cards/2d.jpg",
                "Cards/3d.jpg", "Cards/4d.jpg", "Cards/5d.jpg", "Cards/6d.jpg",
                "Cards/7d.jpg", "Cards/8d.jpg", "Cards/9d.jpg", "Cards/10d.jpg",
                "Cards/jackd.jpg", "Cards/queend.jpg", "Cards/kingd.jpg", "Cards/aceh.jpg",
                "Cards/2h.jpg", "Cards/3h.jpg", "Cards/4h.jpg", "Cards/5h.jpg",
                "Cards/6h.jpg", "Cards/7h.jpg", "Cards/8h.jpg", "Cards/9h.jpg",
                "Cards/10h.jpg", "Cards/jackh.jpg", "Cards/queenh.jpg", "Cards/kingh.jpg"
            };

        CARDS = new ArrayList<>();
        for (String n : names) CARDS.add(n);

        player1cards = new ArrayList<>();
        player2cards = new ArrayList<>();
        player1suits = new ArrayList<>();
        player2suits = new ArrayList<>();
    }

    private void initUIComponents() {


        JTextArea rules = new JTextArea(
                "Quick & Fun Rules\n" +
                "1. Deal the top player 5 cards — they go first.\n" +
                "2. Pick any cards you don’t like (use the radio buttons) \nand hit Check to swap them.\n" +
                "3. When the top player checks, the bottom player is dealt — \nnow it’s their turn to swap and Check.\n" +
                "4. After both players check, 3 community cards are revealed \nand added to both hands.\n" +
                "5. Score by either making straights (big points) or \ncollecting duplicates (pairs/triples = lotta points).\n" +
                "6. Have 5+ cards of the same suit? Boom — your score ×6 \n(a royal flush of points!). 👑\n" +
                "7. Win the round by having the higher score. First to 2 \nrounds wins the match.\n" +
                "8. Tip: swap bold — go for straights or load up on the \nsame ranks. Surprise your opponent!\n\n" +
                "Short scoring cheat: Straights = (sum of straight) × 5. \nOtherwise: for each rank do count² × rank.\n" +
                "Have fun — bluff shamelessly 😈"
            );
        rules.setBounds(750, 20, 350, 300);
        add(rules);
        // Round label
        roundLabel = new JLabel("Round: " + rounds);
        roundLabel.setBounds(300, 0, 200, 30);
        add(roundLabel);

        // Player1 card labels
        c11 = new JLabel(back); c11.setBounds(50, 0, 100, 200); add(c11);
        c12 = new JLabel(back); c12.setBounds(140, 0, 100, 200); add(c12);
        c13 = new JLabel(back); c13.setBounds(230, 0, 100, 200); add(c13);
        c14 = new JLabel(back); c14.setBounds(320, 0, 100, 200); add(c14);
        c15 = new JLabel(back); c15.setBounds(410, 0, 100, 200); add(c15);

        // Player1 labels & controls
        p1Label = new JLabel("Player 1"); p1Label.setBounds(600, 40, 100, 30); add(p1Label);
        s1Label = new JLabel("Score: "); s1Label.setBounds(600, 60, 150, 30); add(s1Label);
        b1 = new JButton("Check"); b1.setBounds(575, 100, 100, 50); add(b1);

        r11 = new JRadioButton("1"); r11.setBounds(75, 155, 50, 30); add(r11);
        r12 = new JRadioButton("2"); r12.setBounds(165, 155, 50, 30); add(r12);
        r13 = new JRadioButton("3"); r13.setBounds(255, 155, 50, 30); add(r13);
        r14 = new JRadioButton("4"); r14.setBounds(345, 155, 50, 30); add(r14);
        r15 = new JRadioButton("5"); r15.setBounds(435, 155, 50, 30); add(r15);

        // Final (community) card backs
        f1 = new JLabel(back); f1.setBounds(130, 150, 100, 200); add(f1);
        f2 = new JLabel(back); f2.setBounds(220, 150, 100, 200); add(f2);
        f3 = new JLabel(back); f3.setBounds(310, 150, 100, 200); add(f3);

        // Player2 labels and cards
        c21 = new JLabel(back); c21.setBounds(50, 300, 100, 200); add(c21);
        c22 = new JLabel(back); c22.setBounds(140, 300, 100, 200); add(c22);
        c23 = new JLabel(back); c23.setBounds(230, 300, 100, 200); add(c23);
        c24 = new JLabel(back); c24.setBounds(320, 300, 100, 200); add(c24);
        c25 = new JLabel(back); c25.setBounds(410, 300, 100, 200); add(c25);

        p2Label = new JLabel("Player 2"); p2Label.setBounds(600, 340, 100, 30); add(p2Label);
        s2Label = new JLabel("Score: "); s2Label.setBounds(600, 360, 150, 30); add(s2Label);
        b2 = new JButton("Check"); b2.setBounds(575, 400, 100, 50); add(b2);

        r21 = new JRadioButton("1"); r21.setBounds(75, 455, 50, 30); add(r21);
        r22 = new JRadioButton("2"); r22.setBounds(165, 455, 50, 30); add(r22);
        r23 = new JRadioButton("3"); r23.setBounds(255, 455, 50, 30); add(r23);
        r24 = new JRadioButton("4"); r24.setBounds(345, 455, 50, 30); add(r24);
        r25 = new JRadioButton("5"); r25.setBounds(435, 455, 50, 30); add(r25);

        // Next round button
        nextRoundButton = new JButton("Next Round");
        nextRoundButton.setBounds(550, 220, 150, 50);
        add(nextRoundButton);

        // wire actions (listeners). We remove any existing listeners first (safety)
        setupChange1Listener();
        setupChange2Listener();
    }

    // remove existing and set a fresh listener for Player1 Check button
    private void setupChange1Listener() {
        for (ActionListener al : b1.getActionListeners()) b1.removeActionListener(al);

        b1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // prevent double-click / repeated actions
                    b1.setEnabled(false);

                    // replace selected cards for player1
                    if (r11.isSelected()) {
                        c11.setIcon(random1()); player1cards.set(0, 0); player1suits.set(0, 'x');
                    }
                    if (r12.isSelected()) {
                        c12.setIcon(random1()); player1cards.set(1, 0); player1suits.set(1, 'x');
                    }
                    if (r13.isSelected()) {
                        c13.setIcon(random1()); player1cards.set(2, 0); player1suits.set(2, 'x');
                    }
                    if (r14.isSelected()) {
                        c14.setIcon(random1()); player1cards.set(3, 0); player1suits.set(3, 'x');
                    }
                    if (r15.isSelected()) {
                        c15.setIcon(random1()); player1cards.set(4, 0); player1suits.set(4, 'x');
                    }

                    // disable radio buttons for p1
                    r11.setEnabled(false); r12.setEnabled(false); r13.setEnabled(false);
                    r14.setEnabled(false); r15.setEnabled(false);

                    // compute and show p1 intermediate score (uses 5 cards currently present)
                    int score1 = score(player1suits, player1cards);
                    s1Label.setText("Score: " + score1);

                    // Now deal Player2's real hand (only now)
                    drawc2();

                    // Make sure Player2's check button has a fresh listener (setupChange2Listener already did this
                    // during initialization, but this is safe if re-called)
                    setupChange2Listener();
                }
            });
    }

    // remove existing and set a fresh listener for Player2 Check button
    private void setupChange2Listener() {
        for (ActionListener al : b2.getActionListeners()) b2.removeActionListener(al);

        b2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // prevent double-clicks
                    b2.setEnabled(false);

                    // change selected player2 cards
                    if (r21.isSelected()) {
                        c21.setIcon(random2()); player2cards.set(0, 0); player2suits.set(0, 'x');
                    }
                    if (r22.isSelected()) {
                        c22.setIcon(random2()); player2cards.set(1, 0); player2suits.set(1, 'x');
                    }
                    if (r23.isSelected()) {
                        c23.setIcon(random2()); player2cards.set(2, 0); player2suits.set(2, 'x');
                    }
                    if (r24.isSelected()) {
                        c24.setIcon(random2()); player2cards.set(3, 0); player2suits.set(3, 'x');
                    }
                    if (r25.isSelected()) {
                        c25.setIcon(random2()); player2cards.set(4, 0); player2suits.set(4, 'x');
                    }

                    // disable radio buttons for p2
                    r21.setEnabled(false); r22.setEnabled(false); r23.setEnabled(false);
                    r24.setEnabled(false); r25.setEnabled(false);

                    // compute and display intermediate score for player2
                    int interim2 = score(player2suits, player2cards);
                    s2Label.setText("Score: " + interim2);

                    // reveal final community cards
                    drawF();

                    // compute final scores and display
                    finalscores();

                    // after final cards and final scoring, nextRound is available to be pressed by user
                    // (we don't auto-advance here; user presses Next Round)
                }
            });
    }

    private void drawc1() {
        // draw five cards for player1 and populate lists
        c11.setIcon(random1());
        c12.setIcon(random1());
        c13.setIcon(random1());
        c14.setIcon(random1());
        c15.setIcon(random1());

        // ensure P1 radio buttons and check enabled
        r11.setEnabled(true); r12.setEnabled(true); r13.setEnabled(true);
        r14.setEnabled(true); r15.setEnabled(true);
        r11.setSelected(false); r12.setSelected(false); r13.setSelected(false);
        r14.setSelected(false); r15.setSelected(false);
        b1.setEnabled(true);

        // ensure P2 UI shows backs until drawn
        c21.setIcon(back); c22.setIcon(back); c23.setIcon(back); c24.setIcon(back); c25.setIcon(back);
        s1Label.setText("");
        s2Label.setText("");
        f1.setIcon(back); f2.setIcon(back); f3.setIcon(back);
    }

    private Icon random1() {
        int index = random.nextInt(CARDS.size());
        String cardName = CARDS.get(index);
        char ch = cardName.charAt(6);
        if (ch == 'a') player1cards.add(14);
        else if (ch == 'k') player1cards.add(13);
        else if (ch == 'q') player1cards.add(12);
        else if (ch == 'j') player1cards.add(11);
        else if (ch == '1') player1cards.add(10);
        else player1cards.add(Integer.parseInt(String.valueOf(ch)));

        char suit = cardName.charAt(cardName.length() - 5);
        player1suits.add(suit);

        CARDS.remove(index);
        return new ImageIcon(getClass().getResource(cardName));
    }

    private void drawc2() {
        // fill player2cards and suits and show them (only called after Player1 presses Check)
        c21.setIcon(random2());
        c22.setIcon(random2());
        c23.setIcon(random2());
        c24.setIcon(random2());
        c25.setIcon(random2());

        // enable player2 controls
        r21.setEnabled(true); r22.setEnabled(true); r23.setEnabled(true);
        r24.setEnabled(true); r25.setEnabled(true);
        r21.setSelected(false); r22.setSelected(false); r23.setSelected(false);
        r24.setSelected(false); r25.setSelected(false);
        b2.setEnabled(true);
    }

    private Icon random2() {
        int index = random.nextInt(CARDS.size());
        String cardName = CARDS.get(index);
        char ch = cardName.charAt(6);
        if (ch == 'a') player2cards.add(14);
        else if (ch == 'k') player2cards.add(13);
        else if (ch == 'q') player2cards.add(12);
        else if (ch == 'j') player2cards.add(11);
        else if (ch == '1') player2cards.add(10);
        else player2cards.add(Integer.parseInt(String.valueOf(ch)));

        char suit = cardName.charAt(cardName.length() - 5);
        player2suits.add(suit);

        CARDS.remove(index);
        return new ImageIcon(getClass().getResource(cardName));
    }

    private void drawF() {
        f1.setIcon(randomF());
        f2.setIcon(randomF());
        f3.setIcon(randomF());
    }

    private Icon randomF() {
        int index = random.nextInt(CARDS.size());
        String cardName = CARDS.get(index);
        CARDS.remove(index);
        char ch = cardName.charAt(6);
        int val;
        if (ch == 'a') val = 14;
        else if (ch == 'k') val = 13;
        else if (ch == 'q') val = 12;
        else if (ch == 'j') val = 11;
        else if (ch == '1') val = 10;
        else val = Integer.parseInt(String.valueOf(ch));

        // add to both players
        player1cards.add(val);
        player2cards.add(val);

        char suit = cardName.charAt(cardName.length() - 5);
        player1suits.add(suit);
        player2suits.add(suit);

        return new ImageIcon(getClass().getResource(cardName));
    }

    private void finalscores() {
        int score1 = finall(player1suits, player1cards);
        s1Label.setText("Score: " + score1);

        int score2 = finall(player2suits, player2cards);
        s2Label.setText("Score: " + score2);
    }

    // scoring used when only 5 cards (intermediate) - the logic was the same earlier; now returns int
    private int score(ArrayList<Character> suits, ArrayList<Integer> cards) {
        // make a copy of cards for sorting and processing so original isn't unintentionally mutated
        ArrayList<Integer> copy = new ArrayList<>(cards);

        // remove zeros (used as placeholders when a card is changed)
        copy.removeIf(n -> n == 0);

        // ensure exactly 5 exists when called from intermediate scoring: if less, treat as whatever present
        copy.sort(Integer::compareTo);

        int sum = 0;
        if (copy.size() >= 5) {
            // check 5-card straight in any contiguous sequence of 5 in the list
            boolean straightFound = false;
            for (int start = 0; start + 4 < copy.size(); start++) {
                int a = copy.get(start), b = copy.get(start + 1), c = copy.get(start + 2), d = copy.get(start + 3), e = copy.get(start + 4);
                if (a == b - 1 && a == c - 2 && a == d - 3 && a == e - 4) {
                    sum = (a + b + c + d + e) * 5;
                    straightFound = true;
                    break;
                }
            }
            if (!straightFound) {
                // frequency scoring
                int[] cnt = new int[15]; // indices 0..14, we'll use 2..14
                for (int v : copy) if (v >= 2 && v <= 14) cnt[v]++;
                for (int v = 2; v <= 14; v++) {
                    sum += cnt[v] * cnt[v] * v;
                }
            }
        } else {
            // fallback: frequency scoring on whatever cards present
            int[] cnt = new int[15];
            for (int v : copy) if (v >= 2 && v <= 14) cnt[v]++;
            for (int v = 2; v <= 14; v++) {
                sum += cnt[v] * cnt[v] * v;
            }
        }

        // check suits
        int cclub = 0, cspade = 0, ceart = 0, cdiamond = 0;
        for (char s : suits) {
            if (s == 'c') cclub++;
            if (s == 's') cspade++;
            if (s == 'h') ceart++;
            if (s == 'd') cdiamond++;
        }
        if (cclub >= 5 || cspade >= 5 || ceart >= 5 || cdiamond >= 5) sum *= 6;
        return sum;
    }

    // final scoring for 8 cards (or whatever is in the list). This mirrors your original finall(...) but returns int.
    private int finall(ArrayList<Character> suits, ArrayList<Integer> cards) {
        ArrayList<Integer> copy = new ArrayList<>(cards);
        copy.sort(Integer::compareTo);

        int sum = 0;
        if (copy.size() >= 8) {
            // check for longest straight (8 down to 5)
            // try 8-length
            int first = copy.get(0), second = copy.get(1), third = copy.get(2), fourth = copy.get(3),
            fifth = copy.get(4), sixth = copy.get(5), seventh = copy.get(6), eigth = copy.get(7);

            if (first == second - 1 && first == third - 2 && first == fourth - 3 &&
            first == fifth - 4 && first == sixth - 5 && first == seventh - 6 && first == eigth - 7) {
                sum = (first + second + third + fourth + fifth + sixth + seventh + eigth) * 5;
            } else if (first == second - 1 && first == third - 2 && first == fourth - 3 &&
            first == fifth - 4 && first == sixth - 5 && first == seventh - 6) {
                sum = (first + second + third + fourth + fifth + sixth + seventh) * 5 + eigth;
            } else if (second == third - 1 && second == fourth - 2 && second == fifth - 3 &&
            second == sixth - 4 && second == seventh - 5 && second == eigth - 6) {
                sum = first + (second + third + fourth + fifth + sixth + seventh + eigth) * 5;
            } else if (first == second - 1 && first == third - 2 && first == fourth - 3 &&
            first == fifth - 4 && first == sixth - 5) {
                sum = (first + second + third + fourth + fifth + sixth) * 5 + seventh + eigth;
            } else if (second == third - 1 && second == fourth - 2 && second == fifth - 3 &&
            second == sixth - 4 && second == seventh - 5) {
                sum = first + (second + third + fourth + fifth + sixth + seventh) * 5 + eigth;
            } else if (third == fourth - 1 && third == fifth - 2 && third == sixth - 3 &&
            third == seventh - 4 && third == eigth - 5) {
                sum = first + second + (third + fourth + fifth + sixth + seventh) * 5 + eigth;
            } else if (first == second - 1 && first == third - 2 && first == fourth - 3 && first == fifth - 4) {
                sum = (first + second + third + fourth + fifth) * 5 + sixth + seventh + eigth;
            } else if (second == third - 1 && second == fourth - 2 && second == fifth - 3 && second == sixth - 4) {
                sum = first + (second + third + fourth + fifth + sixth) * 5 + seventh + eigth;
            } else if (third == fourth - 1 && third == fifth - 2 && third == sixth - 3 && third == seventh - 4) {
                sum = first + second + (third + fourth + fifth + sixth + seventh) * 5 + eigth;
            } else if (fourth == fifth - 1 && fourth == sixth - 2 && fourth == seventh - 3 && fourth == eigth - 4) {
                sum = first + second + third + (fourth + fifth + sixth + seventh + eigth) * 5;
            } else {
                // frequency scoring
                int[] cnt = new int[15];
                for (int v : copy) if (v >= 2 && v <= 14) cnt[v]++;
                for (int v = 2; v <= 14; v++) sum += cnt[v] * cnt[v] * v;
            }
        } else {
            // fallback: frequency scoring for whatever cards there are
            int[] cnt = new int[15];
            for (int v : copy) if (v >= 2 && v <= 14) cnt[v]++;
            for (int v = 2; v <= 14; v++) sum += cnt[v] * cnt[v] * v;
        }

        int cclub = 0, cspade = 0, ceart = 0, cdiamond = 0;
        for (char s : suits) {
            if (s == 'c') cclub++;
            if (s == 's') cspade++;
            if (s == 'h') ceart++;
            if (s == 'd') cdiamond++;
        }
        if (cclub >= 5 || cspade >= 5 || ceart >= 5 || cdiamond >= 5) sum *= 6;
        return sum;
    }

    private void setupNextRoundListener() {
        // remove previous if any
        for (ActionListener al : nextRoundButton.getActionListeners()) nextRoundButton.removeActionListener(al);

        nextRoundButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // If final cards haven't been revealed yet (player2 hasn't checked), do nothing
                    // (optional guard) — or you can allow next round only after both players finished.
                    // We'll allow next round only when final cards are revealed (f1 != back)
                    if (f1.getIcon() == back || f2.getIcon() == back || f3.getIcon() == back) {
                        // not finished yet
                        JOptionPane.showMessageDialog(null, "Finish the current round first (both players must check).", "Round not finished", JOptionPane.PLAIN_MESSAGE);
                        return;
                    }

                    int final1 = finall(player1suits, player1cards);
                    int final2 = finall(player2suits, player2cards);

                    // apply original round-role logic and wins counting
                    if (rounds == 1) {
                        if (final1 > final2) win1++; else win2++;
                        rounds++;
                    } else if (rounds == 2) {
                        // original code had swapped notion: but final1>final2 meant player2 wins in original branch;
                        // to preserve original behavior exactly, use same comparison as original:
                        if (final1 > final2) {
                            win2++;
                            if (win2 == 2) {
                                JOptionPane.showMessageDialog(null, "Player2 WON! Rounds won " + win2, "WINNER", JOptionPane.PLAIN_MESSAGE);
                                disableAllControls();
                                return;
                            }
                        } else {
                            win1++;
                            if (win1 == 2) {
                                JOptionPane.showMessageDialog(null, "Player1 WON! Rounds won " + win1, "WINNER", JOptionPane.PLAIN_MESSAGE);
                                disableAllControls();
                                return;
                            }
                        }
                        if (win1 == 1 && win2 == 1) {
                            rounds++;
                        }
                    } else if (rounds == 3) {
                        if (final1 > final2) win1++; else win2++;
                        if (win1 == 2) JOptionPane.showMessageDialog(null, "Player1 WON! Rounds won " + win1, "WINNER", JOptionPane.PLAIN_MESSAGE);
                        if (win2 == 2) JOptionPane.showMessageDialog(null, "Player2 WON! Rounds won " + win2, "WINNER", JOptionPane.PLAIN_MESSAGE);
                        disableAllControls();
                        return;
                    }

                    // start new round by resetting only game state and UI (do not re-create components)
                    startNewRound();
                }
            });
    }

    private void disableAllControls() {
        nextRoundButton.setEnabled(false);
        b1.setEnabled(false);
        b2.setEnabled(false);
    }

    private void startNewRound() {
        // reset round label
        roundLabel.setText("Round: " + rounds);

        // reset/clear lists and prepare a fresh (partial) deck if you want
        // NOTE: original code called draftt() to completely refill deck; to preserve that behaviour we will
        // reinitialize the deck and state (like starting fresh). If you'd prefer to continue with remaining cards,
        // remove the draftt() behavior and simply clear player arrays only.
        initDeckAndState();

        // reset UI to backs and clear lists
        // reset player1 UI
        c11.setIcon(back); c12.setIcon(back); c13.setIcon(back); c14.setIcon(back); c15.setIcon(back);
        // reset player2 UI
        c21.setIcon(back); c22.setIcon(back); c23.setIcon(back); c24.setIcon(back); c25.setIcon(back);
        // reset finals
        f1.setIcon(back); f2.setIcon(back); f3.setIcon(back);

        // reset labels
        s1Label.setText("");
        s2Label.setText("");
        p1Label.setText((rounds == 1 || rounds == 3) ? "Player 1" : "Player 2");
        p2Label.setText((rounds == 1 || rounds == 3) ? "Player 2" : "Player 1");

        // re-enable radios & checks
        r11.setEnabled(true); r12.setEnabled(true); r13.setEnabled(true); r14.setEnabled(true); r15.setEnabled(true);
        r11.setSelected(false); r12.setSelected(false); r13.setSelected(false); r14.setSelected(false); r15.setSelected(false);
        r21.setEnabled(false); r22.setEnabled(false); r23.setEnabled(false); r24.setEnabled(false); r25.setEnabled(false);
        r21.setSelected(false); r22.setSelected(false); r23.setSelected(false); r24.setSelected(false); r25.setSelected(false);

        b1.setEnabled(true);
        b2.setEnabled(false); // until player1 presses check

        // draw new player1 hand for next round
        drawc1();

        // re-wire listeners cleanly (they remove old ones internally)
        setupChange1Listener();
        setupChange2Listener();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HighLowCardGame());
    }
}
