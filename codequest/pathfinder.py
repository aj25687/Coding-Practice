def withindim(xval, yval, dim):
    return 0 <= xval and xval < dim and 0 <= yval and yval < dim

def numpossibilities(y,x):
    global maze, tot_poss

    if withindim(y,x, dim) and maze[y][x]:

        if x == dim - 1 and y == dim - 1:
            tot_poss += 1
        else: 
            maze[y][x] = 0
            for yn,xn in [(y,x+1),(y,x-1),(y-1,x),(y+1,x)]:
                numpossibilities(yn,xn)
            maze[y][x] = 1


for i in range(int(input())):
    dim = int(input())
    maze = []

    for j in range(dim):
        line = input()
        tflist = list(map(lambda n: n=="1", line))
        maze.append(tflist)

    tot_poss = 0
    numpossibilities(0,0)
    print(tot_poss)