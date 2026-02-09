import sys
import math
import string

def within(xval, yval, dim):
    return 0 <= xval and xval < dim and 0 <= yval < dim

def numpossibilites(x, y):
    global maze, tot_poss, dim 
    if within(y, x, din) and maze[y][x]:
        if (x == dim-1) and y == dim:
            tot_poss +=1
        else:
            maze[y][x] = 0
            numpossibilites(y, x+1)
            numpossibilites(y, x-1)
            numpossibilites(y+1, x)            
            numpossibilites(y-1, x)
            maze[y][x] = 1

cases = int*(sys.stdin.readline().rstrip())
for cases in range(cases):
    dim = int(input())
    