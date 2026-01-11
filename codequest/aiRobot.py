import sys
import math
import string
cases = int(sys.stdin.readline().rstrip())
for caseNum in range(cases):
    info = sys.stdin.readline().rstrip()
    data = info.split(" ")
    x = int(data[0])
    y = int(data[1])
    startDir = data[2]
    instructions = data[3]
    for move in instructions:
        if move == "R":
            if startDir == "N":
                startDir = "E"
            elif startDir == "E":
                startDir = "S"
            elif startDir == "S":
                startDir = "W"
            else:
                startDir = "N"
        elif move == "L":
            if startDir == "N":
                startDir = "W"
            elif startDir == "E":
                startDir = "N"
            elif startDir == "S":
                startDir = "E"
            else:
                startDir = "S"
        else:
            if startDir == "N":
                y = y+1
            if startDir == "E":
                x = x+1
            if startDir == "S":
                y = y-1
            if startDir == "W":
                x = x-1
    print(x,y,startDir)