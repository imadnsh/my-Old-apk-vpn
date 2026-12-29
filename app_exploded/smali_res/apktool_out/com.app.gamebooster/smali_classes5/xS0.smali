.class public final enum LxS0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final b:Lbz2;

.field public static final enum c:LxS0;

.field public static final enum d:LxS0;

.field public static final enum e:LxS0;

.field public static final synthetic f:[LxS0;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, LxS0;

    const/4 v1, 0x0

    const-string v2, "trace"

    const-string v3, "Trace"

    invoke-direct {v0, v3, v1, v2}, LxS0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v1, LxS0;

    const/4 v2, 0x1

    const-string v3, "timer"

    const-string v4, "Timer"

    invoke-direct {v1, v4, v2, v3}, LxS0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v2, LxS0;

    const/4 v3, 0x2

    const-string v4, "stacktrace"

    const-string v5, "Stacktrace"

    invoke-direct {v2, v5, v3, v4}, LxS0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v3, LxS0;

    const/4 v4, 0x3

    const-string v5, "debug"

    const-string v6, "Debug"

    invoke-direct {v3, v6, v4, v5}, LxS0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v4, LxS0;

    const/4 v5, 0x4

    const-string v6, "info"

    const-string v7, "Info"

    invoke-direct {v4, v7, v5, v6}, LxS0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, LxS0;->c:LxS0;

    new-instance v5, LxS0;

    const/4 v6, 0x5

    const-string v7, "warn"

    const-string v8, "Warn"

    invoke-direct {v5, v8, v6, v7}, LxS0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, LxS0;->d:LxS0;

    new-instance v6, LxS0;

    const/4 v7, 0x6

    const-string v8, "error"

    const-string v9, "Error"

    invoke-direct {v6, v9, v7, v8}, LxS0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v6, LxS0;->e:LxS0;

    new-instance v7, LxS0;

    const/4 v8, 0x7

    const-string v9, "fatal"

    const-string v10, "Fatal"

    invoke-direct {v7, v10, v8, v9}, LxS0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    filled-new-array/range {v0 .. v7}, [LxS0;

    move-result-object v0

    sput-object v0, LxS0;->f:[LxS0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, Lbz2;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    sput-object v0, LxS0;->b:Lbz2;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LxS0;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LxS0;
    .locals 1

    const-class v0, LxS0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LxS0;

    return-object p0
.end method

.method public static values()[LxS0;
    .locals 1

    sget-object v0, LxS0;->f:[LxS0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LxS0;

    return-object v0
.end method
