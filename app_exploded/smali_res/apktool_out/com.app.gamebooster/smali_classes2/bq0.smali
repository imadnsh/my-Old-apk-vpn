.class public final enum Lbq0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lbq0;

.field public static final synthetic c:[Lbq0;


# instance fields
.field public final a:B


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, Lbq0;

    const-string v1, "ECHO_REPLY"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lbq0;-><init>(Ljava/lang/String;IB)V

    new-instance v1, Lbq0;

    const-string v2, "DESTINATION_UNREACHABLE"

    const/4 v3, 0x1

    const/4 v4, 0x3

    invoke-direct {v1, v2, v3, v4}, Lbq0;-><init>(Ljava/lang/String;IB)V

    new-instance v2, Lbq0;

    const-string v3, "SOURCE_QUENCH"

    const/4 v5, 0x2

    const/4 v6, 0x4

    invoke-direct {v2, v3, v5, v6}, Lbq0;-><init>(Ljava/lang/String;IB)V

    new-instance v3, Lbq0;

    const-string v5, "REDIRECT"

    const/4 v7, 0x5

    invoke-direct {v3, v5, v4, v7}, Lbq0;-><init>(Ljava/lang/String;IB)V

    new-instance v4, Lbq0;

    const-string v5, "ECHO"

    const/16 v8, 0x8

    invoke-direct {v4, v5, v6, v8}, Lbq0;-><init>(Ljava/lang/String;IB)V

    sput-object v4, Lbq0;->b:Lbq0;

    new-instance v5, Lbq0;

    const-string v6, "TIME_EXCEEDED"

    const/16 v8, 0xb

    invoke-direct {v5, v6, v7, v8}, Lbq0;-><init>(Ljava/lang/String;IB)V

    new-instance v6, Lbq0;

    const/4 v7, 0x6

    const/16 v8, 0xc

    const-string v9, "PARAMETER_PROBLEM"

    invoke-direct {v6, v9, v7, v8}, Lbq0;-><init>(Ljava/lang/String;IB)V

    filled-new-array/range {v0 .. v6}, [Lbq0;

    move-result-object v0

    sput-object v0, Lbq0;->c:[Lbq0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IB)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-byte p3, p0, Lbq0;->a:B

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lbq0;
    .locals 1

    const-class v0, Lbq0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lbq0;

    return-object p0
.end method

.method public static values()[Lbq0;
    .locals 1

    sget-object v0, Lbq0;->c:[Lbq0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lbq0;

    return-object v0
.end method
