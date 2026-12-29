.class public abstract Luh2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LF92;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v13, LrO0;

    sget v0, LoO0;->b:F

    const/4 v1, 0x0

    invoke-direct {v13, v0, v1, v1}, LrO0;-><init>(FII)V

    sget-object v0, LF92;->d:LF92;

    sget-object v12, LqP;->a:LVo1;

    const v14, 0xe7ffff

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    invoke-static/range {v0 .. v14}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v0

    sput-object v0, Luh2;->a:LF92;

    return-void
.end method
