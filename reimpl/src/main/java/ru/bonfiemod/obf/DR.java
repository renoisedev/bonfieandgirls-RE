/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_5819
 */
package ru.bonfiemod.obf;

import java.lang.invoke.CallSite;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_5819;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.obf.DP;
import ru.bonfiemod.obf.DQ;
import ru.bonfiemod.obf.Dt;
import ru.bonfiemod.obf.Dv;

public final class DR
implements Dv {
    final int[] board = new int[64];
    boolean over;
    int outcome;
    static final int[] VALUE = new int[]{0, 100, 320, 330, 500, 900, 0};
    Dt lastGirlMove = Dt.MOVE;
    public static final int QUEEN = 5;
    public static final int EMPTY = 0;
    public static final int SIDE = 8;
    public static final int ROOK = 4;
    boolean playerKingMoved;
    boolean girlRookH;
    boolean lastWasCapture;
    public static final int GIRL = 6;
    boolean saidLoneKing;
    public static final int BISHOP = 3;
    boolean playerRookA;
    boolean playerRookH;
    public static final int PAWN = 1;
    Dt afterPlayer;
    public static final int KING = 6;
    boolean girlRookA;
    boolean girlTurn;
    int enPassant = -1;
    public static final int CELLS = 64;
    boolean girlKingMoved;
    public static final int KNIGHT = 2;

    @Override
    public String endEvent(int n) {
        return switch (n) {
            case 1 -> "mated";
            case 2 -> "mate";
            case 3 -> "stalemate";
            default -> null;
        };
    }

    void markRook(int n) {
        switch (n) {
            case 0: {
                this.girlRookA = true;
                break;
            }
            case 7: {
                this.girlRookH = true;
                break;
            }
            case 56: {
                this.playerRookA = true;
                break;
            }
            case 63: {
                this.playerRookH = true;
                break;
            }
        }
    }

    boolean attacked(int n, boolean bl) {
        int[][] nArrayArray;
        int n2 = n % 8;
        int n3 = n / 8;
        int n4 = bl ? 1 : -1;
        for (int i = -1; i <= 1; i += 2) {
            int n5 = n2 - i;
            int n6 = n3 - n4;
            if (!DR.inside(n5, n6) || this.board[n6 * 8 + n5] != (bl ? 7 : 1)) continue;
            return true;
        }
        for (int[] nArray : nArrayArray = new int[][]{{1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}, {-2, 1}, {-1, 2}}) {
            int n7 = n2 + nArray[0];
            int n8 = n3 + nArray[1];
            if (!DR.inside(n7, n8) || this.board[n8 * 8 + n7] != (bl ? 8 : 2)) continue;
            return true;
        }
        int[][] nArrayArray2 = new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        int[][] nArrayArray3 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        if (this.rayHits(n2, n3, nArrayArray2, bl, 3, 5)) {
            return true;
        }
        if (this.rayHits(n2, n3, nArrayArray3, bl, 4, 5)) {
            return true;
        }
        for (int[] nArray : nArrayArray2) {
            if (!this.isKingAt(n2 + nArray[0], n3 + nArray[1], bl)) continue;
            return true;
        }
        for (int[] nArray : nArrayArray3) {
            if (!this.isKingAt(n2 + nArray[0], n3 + nArray[1], bl)) continue;
            return true;
        }
        return false;
    }

    void restore(DQ dQ) {
        System.arraycopy(dQ.board(), 0, this.board, 0, 64);
        this.enPassant = dQ.enPassant();
        this.playerKingMoved = dQ.playerKing();
        this.girlKingMoved = dQ.girlKing();
        this.playerRookA = dQ.pa();
        this.playerRookH = dQ.ph();
        this.girlRookA = dQ.ga();
        this.girlRookH = dQ.gh();
    }

    static class_2561 pieceName(int n, String string) {
        String string2 = switch (n) {
            case 2 -> "knight";
            case 3 -> "bishop";
            case 4 -> "rook";
            case 5 -> "queen";
            case 6 -> "king";
            default -> "pawn";
        };
        String callSite = "bonfie.game.piece." + ((String)string2) + (string);
        return class_2561.method_43471(callSite);
    }

    static int placement(int n, int n2, boolean bl) {
        int n3 = n2 % 8;
        int n4 = n2 / 8;
        int n5 = bl ? n4 : 7 - n4;
        int n6 = 3 - Math.max(Math.abs(n3 - 3), Math.abs(n3 - 4));
        return switch (n) {
            case 1 -> n5 * 6;
            case 2, 3 -> n6 * 6 + n5 * 2;
            case 5 -> n6 * 2;
            default -> 0;
        };
    }

    void slide(List<DP> list, int n, int n2, int n3, boolean bl, int[][] nArray) {
        block0: for (int[] nArray2 : nArray) {
            int n4;
            int n5 = n2;
            int n6 = n3;
            while (DR.inside(n5 += nArray2[0], n6 += nArray2[1]) && !DR.mine(this.board[n4 = n6 * 8 + n5], bl)) {
                list.add(new DP(n, n4, this.board[n4] != 0));
                if (this.board[n4] == 0) continue;
                continue block0;
            }
        }
    }

    DQ snapshot() {
        return new DQ((int[])this.board.clone(), this.enPassant, this.playerKingMoved, this.girlKingMoved, this.playerRookA, this.playerRookH, this.girlRookA, this.girlRookH);
    }

    @Override
    public Dt lastGirlMove() {
        return this.lastGirlMove;
    }

    boolean inCheck(boolean bl) {
        int n = bl ? 12 : 6;
        for (int i = 0; i < 64; ++i) {
            if (this.board[i] != n) continue;
            return this.attacked(i, !bl);
        }
        return false;
    }

    @Override
    public void girlMove(GameDifficulty gameDifficulty, class_5819 class_58192) {
        DP dP;
        List<DP> list = this.legalMoves(true);
        if (list.isEmpty()) {
            this.checkEnd();
            return;
        }
        if (class_58192.method_43057() < gameDifficulty.mistakeChance()) {
            dP = list.get(class_58192.method_43048(list.size()));
        } else {
            int n = switch (gameDifficulty) {
                case EASY -> 1;                case HARD -> 3;                default -> 2;
            };
            dP = list.get(0);
            int n2 = Integer.MIN_VALUE;
            for (DP dP2 : list) {
                DQ dQ = this.snapshot();
                this.applyRaw(dP2);
                int n3 = -this.search(n - 1, -2147483647, 0x7FFFFFFE, false);
                this.restore(dQ);
                if (n3 <= n2) continue;
                n2 = n3;
                dP = dP2;
            }
        }
        this.lastGirlMove = this.describe(dP);
        this.applyRaw(dP);
        if (this.inCheck(false)) {
            this.lastGirlMove = Dt.of("check");
        }
        this.girlTurn = false;
        this.checkEnd();
    }

    public DR() {
        int[] nArray = new int[]{4, 2, 3, 5, 6, 3, 2, 4};
        for (int i = 0; i < 8; ++i) {
            this.board[i] = nArray[i] + 6;
            this.board[8 + i] = 7;
            this.board[48 + i] = 1;
            this.board[56 + i] = nArray[i];
        }
    }

    @Override
    public boolean wasSmart(int n) {
        return this.lastWasCapture;
    }

    boolean loneKing(boolean bl) {
        for (int n : this.board) {
            if (n == 0 || DR.isGirl(n) != bl || DR.type(n) == 6) continue;
            return false;
        }
        return true;
    }

    void steps(List<DP> list, int n, int n2, int n3, boolean bl, int[][] nArray) {
        for (int[] nArray2 : nArray) {
            int n4;
            int n5 = n2 + nArray2[0];
            int n6 = n3 + nArray2[1];
            if (!DR.inside(n5, n6) || DR.mine(this.board[n4 = n6 * 8 + n5], bl)) continue;
            list.add(new DP(n, n4, this.board[n4] != 0));
        }
    }

    void applyRaw(DP dP) {
        int n;
        int n2 = this.board[dP.from()];
        boolean bl = DR.isGirl(n2);
        int n3 = DR.type(n2);
        int n4 = dP.from();
        int n5 = dP.to();
        int n6 = -1;
        if (n3 == 1) {
            if (n5 == this.enPassant) {
                n = bl ? n5 - 8 : n5 + 8;
                this.board[n] = 0;
            }
            if (Math.abs(n5 / 8 - n4 / 8) == 2) {
                int n7 = n6 = bl ? n4 + 8 : n4 - 8;
            }
        }
        if (n3 == 6 && Math.abs(n5 % 8 - n4 % 8) == 2) {
            n = n4 / 8;
            if (n5 % 8 == 6) {
                this.board[n * 8 + 5] = this.board[n * 8 + 7];
                this.board[n * 8 + 7] = 0;
            } else {
                this.board[n * 8 + 3] = this.board[n * 8 + 0];
                this.board[n * 8 + 0] = 0;
            }
        }
        this.board[n4] = 0;
        n = n5 / 8;
        if (n3 == 1 && (n == 0 || n == 7)) {
            n2 = bl ? 11 : 5;
        }
        this.board[n5] = n2;
        this.enPassant = n6;
        if (n3 == 6) {
            if (bl) {
                this.girlKingMoved = true;
            } else {
                this.playerKingMoved = true;
            }
        }
        this.markRook(n4);
        this.markRook(n5);
    }

    @Override
    public boolean isOver() {
        return this.over;
    }

    @Override
    public int outcome() {
        return this.over ? this.outcome : 0;
    }

    List<DP> pseudoMoves(boolean bl) {
        ArrayList<DP> arrayList = new ArrayList<DP>();
        block8: for (int i = 0; i < 64; ++i) {
            int n = this.board[i];
            if (!DR.mine(n, bl)) continue;
            int n2 = i % 8;
            int n3 = i / 8;
            switch (DR.type(n)) {
                case 1: {
                    this.pawnMoves(arrayList, i, n2, n3, bl);
                    continue block8;
                }
                case 2: {
                    this.steps(arrayList, i, n2, n3, bl, new int[][]{{1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}, {-2, 1}, {-1, 2}});
                    continue block8;
                }
                case 3: {
                    this.slide(arrayList, i, n2, n3, bl, new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}});
                    continue block8;
                }
                case 4: {
                    this.slide(arrayList, i, n2, n3, bl, new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}});
                    continue block8;
                }
                case 5: {
                    this.slide(arrayList, i, n2, n3, bl, new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}});
                    continue block8;
                }
                case 6: {
                    this.steps(arrayList, i, n2, n3, bl, new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}});
                    this.castling(arrayList, bl);
                    continue block8;
                }
            }
        }
        return arrayList;
    }

    int search(int n, int n2, int n3, boolean bl) {
        if (n <= 0) {
            return this.evaluate(bl);
        }
        List<DP> list = this.legalMoves(bl);
        if (list.isEmpty()) {
            return this.inCheck(bl) ? -30000 : 0;
        }
        int n4 = -2147483647;
        for (DP dP : list) {
            DQ dQ = this.snapshot();
            this.applyRaw(dP);
            int n5 = -this.search(n - 1, -n3, -n2, !bl);
            this.restore(dQ);
            if (n5 > n4) {
                n4 = n5;
            }
            if (n4 > n2) {
                n2 = n4;
            }
            if (n2 < n3) continue;
            break;
        }
        return n4;
    }

    int evaluate(boolean bl) {
        int n = 0;
        for (int i = 0; i < 64; ++i) {
            int n2 = this.board[i];
            if (n2 == 0) continue;
            int n3 = DR.type(n2);
            int n4 = VALUE[n3] + DR.placement(n3, i, DR.isGirl(n2));
            n += DR.isGirl(n2) == bl ? n4 : -n4;
        }
        return n;
    }

    void noteAfterPlayerMove() {
        this.afterPlayer = null;
        if (this.over) {
            return;
        }
        if (!this.saidLoneKing && this.loneKing(true)) {
            this.saidLoneKing = true;
            this.afterPlayer = Dt.of("lone_king");
            return;
        }
        if (this.inCheck(true)) {
            this.afterPlayer = Dt.of("in_check");
        }
    }

    public static boolean isGirl(int n) {
        return n > 6;
    }

    static boolean mine(int n, boolean bl) {
        return n != 0 && DR.isGirl(n) == bl;
    }

    Dt describe(DP dP) {
        int n = DR.type(this.board[dP.from()]);
        if (n == 1 && dP.to() / 8 == 7) {
            return Dt.of("promote");
        }
        if (dP.capture()) {
            int n2 = this.board[dP.to()];
            return new Dt("take", DR.pieceName(n2 == 0 ? 1 : DR.type(n2), ".acc"));
        }
        if (n == 6 && Math.abs(dP.to() % 8 - dP.from() % 8) == 2) {
            return Dt.of("castle");
        }
        return new Dt("move", DR.pieceName(n, ".inst"));
    }

    void castling(List<DP> list, boolean bl) {
        boolean bl2;
        boolean bl3;
        int n = bl ? 0 : 7;
        int n2 = n * 8 + 4;
        if (this.board[n2] != (bl ? 12 : 6)) {
            return;
        }
        if (bl ? this.girlKingMoved : this.playerKingMoved) {
            return;
        }
        if (this.inCheck(bl)) {
            return;
        }
        boolean bl4 = bl3 = bl ? this.girlRookH : this.playerRookH;
        if (!bl3 && this.board[n * 8 + 7] == (bl ? 10 : 4) && this.board[n * 8 + 5] == 0 && this.board[n * 8 + 6] == 0 && !this.attacked(n * 8 + 5, !bl)) {
            list.add(new DP(n2, n * 8 + 6, false));
        }
        boolean bl5 = bl2 = bl ? this.girlRookA : this.playerRookA;
        if (!bl2 && this.board[n * 8 + 0] == (bl ? 10 : 4) && this.board[n * 8 + 1] == 0 && this.board[n * 8 + 2] == 0 && this.board[n * 8 + 3] == 0 && !this.attacked(n * 8 + 3, !bl)) {
            list.add(new DP(n2, n * 8 + 2, false));
        }
    }

    public List<DP> legalMoves(boolean bl) {
        ArrayList<DP> arrayList = new ArrayList<DP>();
        for (DP dP : this.pseudoMoves(bl)) {
            DQ dQ = this.snapshot();
            this.applyRaw(dP);
            boolean bl2 = !this.inCheck(bl);
            this.restore(dQ);
            if (!bl2) continue;
            arrayList.add(dP);
        }
        return arrayList;
    }

    static DP find(List<DP> list, int n, int n2) {
        for (DP dP : list) {
            if (dP.from() != n || dP.to() != n2) continue;
            return dP;
        }
        return null;
    }

    public static int type(int n) {
        return n > 6 ? n - 6 : n;
    }

    @Override
    public int[] board() {
        return this.board;
    }

    @Override
    public boolean girlToMove() {
        return this.girlTurn && !this.over;
    }

    static boolean inside(int n, int n2) {
        return n >= 0 && n2 >= 0 && n < 8 && n2 < 8;
    }

    @Override
    public boolean playerMove(int n) {
        if (this.over || this.girlTurn) {
            return false;
        }
        int n2 = n / 64;
        int n3 = n % 64;
        if (n2 < 0 || n2 >= 64 || n3 < 0 || n3 >= 64) {
            return false;
        }
        DP dP = DR.find(this.legalMoves(false), n2, n3);
        if (dP == null) {
            return false;
        }
        this.lastWasCapture = dP.capture();
        this.applyRaw(dP);
        this.girlTurn = true;
        this.noteAfterPlayerMove();
        this.checkEnd();
        return true;
    }

    boolean isKingAt(int n, int n2, boolean bl) {
        return DR.inside(n, n2) && this.board[n2 * 8 + n] == (bl ? 12 : 6);
    }

    boolean rayHits(int n, int n2, int[][] nArray, boolean bl, int n3, int n4) {
        block0: for (int[] nArray2 : nArray) {
            int n5 = n;
            int n6 = n2;
            while (DR.inside(n5 += nArray2[0], n6 += nArray2[1])) {
                int n7 = this.board[n6 * 8 + n5];
                if (n7 == 0) continue;
                if (DR.isGirl(n7) != bl || DR.type(n7) != n3 && DR.type(n7) != n4) continue block0;
                return true;
            }
        }
        return false;
    }

    void pawnMoves(List<DP> list, int n, int n2, int n3, boolean bl) {
        int n4;
        int n5 = bl ? 1 : -1;
        int n6 = bl ? 1 : 6;
        int n7 = n3 + n5;
        if (DR.inside(n2, n7) && this.board[n7 * 8 + n2] == 0) {
            list.add(new DP(n, n7 * 8 + n2, false));
            n4 = n3 + n5 * 2;
            if (n3 == n6 && this.board[n4 * 8 + n2] == 0) {
                list.add(new DP(n, n4 * 8 + n2, false));
            }
        }
        for (n4 = -1; n4 <= 1; n4 += 2) {
            int n8 = n2 + n4;
            if (!DR.inside(n8, n7)) continue;
            int n9 = n7 * 8 + n8;
            if (this.board[n9] != 0 && !DR.mine(this.board[n9], bl)) {
                list.add(new DP(n, n9, true));
                continue;
            }
            if (n9 != this.enPassant) continue;
            list.add(new DP(n, n9, true));
        }
    }

    @Override
    public Dt afterPlayerMove() {
        return this.afterPlayer;
    }

    void checkEnd() {
        boolean bl = this.girlTurn;
        if (!this.legalMoves(bl).isEmpty()) {
            return;
        }
        this.over = true;
        this.outcome = this.inCheck(bl) ? (bl ? 1 : 2) : 3;
        this.girlTurn = false;
    }
}
