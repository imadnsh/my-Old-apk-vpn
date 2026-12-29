.class public abstract LFb0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[Ls92;

.field public static final b:[I


# direct methods
.method static constructor <clinit>()V
    .locals 11

    sget-object v0, Ls92;->d:Ls92;

    sget-object v2, Ls92;->e:Ls92;

    sget-object v3, Ls92;->f:Ls92;

    sget-object v4, Ls92;->b:Ls92;

    sget-object v5, Ls92;->g:Ls92;

    sget-object v6, Ls92;->h:Ls92;

    sget-object v7, Ls92;->c:Ls92;

    sget-object v8, Ls92;->i:Ls92;

    sget-object v9, Ls92;->j:Ls92;

    move-object v1, v0

    move-object v10, v9

    filled-new-array/range {v0 .. v10}, [Ls92;

    move-result-object v0

    sput-object v0, LFb0;->a:[Ls92;

    const/16 v0, 0xb

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LFb0;->b:[I

    return-void

    :array_0
    .array-data 4
        0x190
        0x2bc
        0x64
        0xc8
        0x12c
        0x190
        0x1f4
        0x258
        0x2bc
        0x320
        0x384
    .end array-data
.end method
