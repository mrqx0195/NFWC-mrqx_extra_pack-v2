package net.mrqx.nfwc.mrqxextrapack.util;

public final class Directions {
    public static final int[][] FOUR_DIRECTION_OFFSET = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    public static final int[][] EIGHT_DIRECTION_OFFSET = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
    public static final int[][] FOUR_DIAGONAL_DIRECTION_OFFSET = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
    
    public static final int[] UP_DIRECTION_OFFSET = {0, -1};
    public static final int[] DOWN_DIRECTION_OFFSET = {0, 1};
    public static final int[] RIGHT_DIRECTION_OFFSET = {1, 0};
    public static final int[] LEFT_DIRECTION_OFFSET = {-1, 0};
    
    public static final int[] UP_LEFT_DIRECTION_OFFSET = {-1, -1};
    public static final int[] UP_RIGHT_DIRECTION_OFFSET = {1, -1};
    public static final int[] DOWN_LEFT_DIRECTION_OFFSET = {-1, 1};
    public static final int[] DOWN_RIGHT_DIRECTION_OFFSET = {1, 1};
}
