.class public abstract LpA0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LRc0;

.field public static final b:[LRc0;

.field public static final c:Lgz2;

.field public static final d:LqA0;


# direct methods
.method static constructor <clinit>()V
    .locals 27

    new-instance v0, LRc0;

    const-string v1, "org.jspecify.nullness"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v1, LRc0;

    const-string v2, "org.jspecify.annotations"

    invoke-direct {v1, v2}, LRc0;-><init>(Ljava/lang/String;)V

    sput-object v1, LpA0;->a:LRc0;

    new-instance v2, LRc0;

    const-string v3, "io.reactivex.rxjava3.annotations"

    invoke-direct {v2, v3}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v3, LRc0;

    const-string v4, "org.checkerframework.checker.nullness.compatqual"

    invoke-direct {v3, v4}, LRc0;-><init>(Ljava/lang/String;)V

    iget-object v4, v2, LRc0;->a:LSc0;

    iget-object v4, v4, LSc0;->a:Ljava/lang/String;

    new-instance v5, LRc0;

    const-string v6, ".Nullable"

    invoke-static {v4, v6}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v6, LRc0;

    const-string v7, ".NonNull"

    invoke-static {v4, v7}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v6, v4}, LRc0;-><init>(Ljava/lang/String;)V

    filled-new-array {v5, v6}, [LRc0;

    move-result-object v4

    sput-object v4, LpA0;->b:[LRc0;

    new-instance v4, Lgz2;

    new-instance v5, LRc0;

    const-string v6, "org.jetbrains.annotations"

    invoke-direct {v5, v6}, LRc0;-><init>(Ljava/lang/String;)V

    sget-object v6, LqA0;->d:LqA0;

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, LRc0;

    const-string v8, "androidx.annotation"

    invoke-direct {v5, v8}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, LRc0;

    const-string v9, "android.support.annotation"

    invoke-direct {v5, v9}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, LRc0;

    const-string v10, "android.annotation"

    invoke-direct {v5, v10}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, LRc0;

    const-string v11, "com.android.annotations"

    invoke-direct {v5, v11}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, LRc0;

    const-string v12, "org.eclipse.jdt.annotation"

    invoke-direct {v5, v12}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v12, Lkotlin/Pair;

    invoke-direct {v12, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, LRc0;

    const-string v13, "org.checkerframework.checker.nullness.qual"

    invoke-direct {v5, v13}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v13, Lkotlin/Pair;

    invoke-direct {v13, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, Lkotlin/Pair;

    invoke-direct {v14, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LRc0;

    const-string v5, "javax.annotation"

    invoke-direct {v3, v5}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v15, Lkotlin/Pair;

    invoke-direct {v15, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LRc0;

    const-string v5, "edu.umd.cs.findbugs.annotations"

    invoke-direct {v3, v5}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LRc0;

    move-object/from16 v16, v5

    const-string v5, "io.reactivex.annotations"

    invoke-direct {v3, v5}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LRc0;

    move-object/from16 v17, v5

    const-string v5, "androidx.annotation.RecentlyNullable"

    invoke-direct {v3, v5}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v5, LqA0;

    move-object/from16 v25, v4

    sget-object v4, LiH1;->c:LiH1;

    move-object/from16 v18, v7

    const/4 v7, 0x4

    invoke-direct {v5, v4, v7}, LqA0;-><init>(LiH1;I)V

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LRc0;

    const-string v5, "androidx.annotation.RecentlyNonNull"

    invoke-direct {v3, v5}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v5, LqA0;

    move-object/from16 v20, v7

    const/4 v7, 0x4

    invoke-direct {v5, v4, v7}, LqA0;-><init>(LiH1;I)V

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LRc0;

    const-string v5, "lombok"

    invoke-direct {v3, v5}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LqA0;

    new-instance v6, LAI0;

    move-object/from16 v21, v5

    const/4 v5, 0x2

    move-object/from16 v22, v7

    const/4 v7, 0x1

    move-object/from16 v23, v8

    const/4 v8, 0x0

    invoke-direct {v6, v5, v7, v8}, LAI0;-><init>(III)V

    sget-object v5, LiH1;->d:LiH1;

    invoke-direct {v3, v4, v6, v5}, LqA0;-><init>(LiH1;LAI0;LiH1;)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LqA0;

    new-instance v3, LAI0;

    move-object/from16 v26, v6

    const/4 v6, 0x2

    invoke-direct {v3, v6, v7, v8}, LAI0;-><init>(III)V

    invoke-direct {v0, v4, v3, v5}, LqA0;-><init>(LiH1;LAI0;LiH1;)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LqA0;

    new-instance v1, LAI0;

    const/16 v6, 0x8

    invoke-direct {v1, v7, v6, v8}, LAI0;-><init>(III)V

    invoke-direct {v0, v4, v1, v5}, LqA0;-><init>(LiH1;LAI0;LiH1;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LRc0;

    const-string v2, "jakarta.annotation"

    invoke-direct {v0, v2}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v2, LqA0;

    new-instance v6, LAI0;

    move-object/from16 v19, v1

    const/4 v1, 0x2

    const/4 v7, 0x4

    invoke-direct {v6, v1, v7, v8}, LAI0;-><init>(III)V

    invoke-direct {v2, v4, v6, v5}, LqA0;-><init>(LiH1;LAI0;LiH1;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v24, v1

    move v0, v7

    move-object/from16 v7, v18

    move-object/from16 v18, v20

    move-object/from16 v20, v21

    move-object/from16 v8, v23

    move-object/from16 v21, v26

    move-object/from16 v23, v19

    move-object/from16 v19, v22

    move-object/from16 v22, v3

    filled-new-array/range {v7 .. v24}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    move-object/from16 v2, v25

    invoke-direct {v2, v1}, Lgz2;-><init>(Ljava/util/Map;)V

    sput-object v2, LpA0;->c:Lgz2;

    new-instance v1, LqA0;

    invoke-direct {v1, v4, v0}, LqA0;-><init>(LiH1;I)V

    sput-object v1, LpA0;->d:LqA0;

    return-void
.end method
