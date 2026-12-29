.class public abstract LIw1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[Lgw2;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    new-instance v0, Ld90;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ld90;-><init>(I)V

    new-instance v2, Ld90;

    const/16 v3, 0x8

    invoke-direct {v2, v3}, Ld90;-><init>(I)V

    new-instance v4, Ld90;

    const/4 v5, 0x2

    invoke-direct {v4, v5}, Ld90;-><init>(I)V

    new-instance v6, Ld90;

    const/4 v7, 0x5

    invoke-direct {v6, v7}, Ld90;-><init>(I)V

    new-instance v8, Ld90;

    const/4 v9, 0x6

    invoke-direct {v8, v9}, Ld90;-><init>(I)V

    new-instance v10, Ld90;

    const/4 v11, 0x7

    invoke-direct {v10, v11}, Ld90;-><init>(I)V

    new-instance v12, Ld90;

    const/4 v13, 0x0

    invoke-direct {v12, v13}, Ld90;-><init>(I)V

    new-instance v14, Ld90;

    const/4 v15, 0x3

    invoke-direct {v14, v15}, Ld90;-><init>(I)V

    move/from16 v16, v1

    new-instance v1, Ld90;

    move/from16 v17, v3

    const/4 v3, 0x1

    invoke-direct {v1, v3}, Ld90;-><init>(I)V

    move/from16 v18, v3

    const/16 v3, 0x9

    new-array v3, v3, [Lgw2;

    aput-object v0, v3, v13

    aput-object v2, v3, v18

    aput-object v4, v3, v5

    aput-object v6, v3, v15

    aput-object v8, v3, v16

    aput-object v10, v3, v7

    aput-object v12, v3, v9

    aput-object v14, v3, v11

    aput-object v1, v3, v17

    sput-object v3, LIw1;->a:[Lgw2;

    return-void
.end method
