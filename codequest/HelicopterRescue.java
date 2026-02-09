package codequest;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class HelicopterRescue {
    record LandingZone(int elevation, int y, int x) {}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int numTestCases = Integer.parseInt(sc.nextLine().trim());

        while (numTestCases-- > 0) {
            if (!sc.hasNextInt()) break;
            int H = sc.nextInt();
            int W = sc.nextInt();
            
            int[][] elevations = new int[H][W];
            boolean[][] isWater = new boolean[H][W];

            for (int i = 0; i < H; i++) {
                for (int j = 0; j < W; j++) {
                    String cellData = sc.next();
                    char type = cellData.charAt(cellData.length() - 1);
                    int elev = Integer.parseInt(cellData.substring(0, cellData.length() - 1));
                    
                    elevations[i][j] = elev;
                    isWater[i][j] = (type == 'W');
                }
            }

            List<LandingZone> candidates = new ArrayList<>();

            for (int y = 0; y < H; y++) {
                for (int x = 0; x < W; x++) {
                    if (isWater[y][x]) continue;
                    if (isLocalMinimum(elevations, y, x, H, W)) {
                        candidates.add(new LandingZone(elevations[y][x], y, x));
                    }
                }
            }

            candidates.sort(Comparator.comparingInt(LandingZone::elevation)
                    .thenComparingInt(LandingZone::y)
                    .thenComparingInt(LandingZone::x));

            for (LandingZone lz : candidates) {
                System.out.println(lz.elevation() + " " + lz.y() + " " + lz.x());
            }
        }
        sc.close();
    }

    private static boolean isLocalMinimum(int[][] grid, int y, int x, int H, int W) {
        int currentElev = grid[y][x];

        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                if (dy == 0 && dx == 0) continue; // Skip self

                int ny = y + dy;
                int nx = x + dx;

                if (ny >= 0 && ny < H && nx >= 0 && nx < W) {
                    if (grid[ny][nx] < currentElev) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
} 
