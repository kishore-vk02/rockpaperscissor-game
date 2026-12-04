# Rock Paper Scissors Game

##  Project Description
Rock Paper Scissors is a simple console-based game developed using Java. The player competes against the computer by choosing one of three options: Rock, Paper, or Scissors.

The computer randomly selects one option, and the program compares both choices to determine the winner.

###  Game Rules
- **Rock beats Scissors**
- **Scissors beats Paper**
- **Paper beats Rock**
- If both the player and computer choose the same option, the result is a tie.

## Technologies Used
- Java
- Scanner Class
- Math.random() Method
- If-Else Conditional Statements
- String Comparison Methods
- Logical Operators

## How It Works
1. The computer randomly generates a number between 0 and 2.
2. Based on the generated number, the computer selects Rock, Paper, or Scissors.
3. The player enters their choice.
4. The input is converted to lowercase using `toLowerCase()` to avoid case-sensitivity issues.
5. The program compares the player's choice with the computer's choice.
6. The winner is decided based on the game rules.
7. The result is displayed on the console.

##  Sample Output

### Example 1: Player Wins
```text
Enter rock, paper, or scissors
rock
You win!
```

### Example 2: Tie
```text
Enter rock, paper, or scissors
paper
It's a tie!
```

### Example 3: Player Loses
```text
Enter rock, paper, or scissors
scissors
You lose! The computer chose rock
```


## Author
Developed as a beginner-level Java programming project to practice core Java concepts and conditional logic.
