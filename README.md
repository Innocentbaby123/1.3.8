# 1.3.8
Mastery Check
Backlog:

1. Read the assignment and the rules
Read the street craps rules.
Compare them to the starter file.
The starter has no roller selection, no betting, no money tracking, and no computer oponent.
2. Step 1

Answer the 5 questions in the coments.
Make a truth table for the point loop (rolled the point? rolled a 7? keep rolling?).

TRUTH TABLE:
A = roll == point
B = roll == 7

A	  B	  A OR B	NOT (A OR B)	NOT A AND NOT B	Result

T	  T	    T	      F	              F	          Can't happen (point is never 7)
T	  F	    T	      F	              F	          Stop, win
F	  T	    T	      F		            F	          Stop, lose
F	  F	    F	      T		            T	          Keep rolling


3. Finish the starter TODOs

Scanner, dice rolls, win/lose logic, the De Morgan loop, and .equals().
Make sure the loop condition updates every time thru the loop.
4. Add Player vs. Computer

Both roll to decide who is the Roller.
Re-roll on ties.
5. Add betting and money

Give both sides starting money.
The Roller sets the bet and the other side matchs it.
Pay the winner after each round.
6. Connect the outcomes to the right side

Pass wins go to the Roller.
Crap and 7 Out wins go to the other side.
7. Add end conditions

Stop when a player runs out of money or chooses to quit.
8. Annotate your code

use comments everywhere to explain things
9. Test every path and make sure no bug

Roller selection and ties.
Come out win and come out loss.
Point hit and 7 Out.
Money updates, and replaying untill someone goes broke.
10. Record your video

Show a full game.
Try to show a win, a loss, and a point round.
11. Submit

Upload the .java file, the video, and your Blueprint answers if there in a seperate file.
