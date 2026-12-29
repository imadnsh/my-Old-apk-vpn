.class public final enum Loq0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Loq0;

.field public static final synthetic c:[Loq0;


# instance fields
.field public final a:B


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Loq0;

    const-string v1, "DESTINATION_UNREACHABLE"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, Loq0;-><init>(Ljava/lang/String;IB)V

    new-instance v1, Loq0;

    const-string v2, "PACKET_TOO_BIG"

    const/4 v4, 0x2

    invoke-direct {v1, v2, v3, v4}, Loq0;-><init>(Ljava/lang/String;IB)V

    new-instance v2, Loq0;

    const-string v3, "TIME_EXCEEDED"

    const/4 v5, 0x3

    invoke-direct {v2, v3, v4, v5}, Loq0;-><init>(Ljava/lang/String;IB)V

    new-instance v3, Loq0;

    const-string v4, "PARAMETER_PROBLEM"

    const/4 v6, 0x4

    invoke-direct {v3, v4, v5, v6}, Loq0;-><init>(Ljava/lang/String;IB)V

    new-instance v4, Loq0;

    const-string v5, "ECHO"

    const/16 v7, -0x80

    invoke-direct {v4, v5, v6, v7}, Loq0;-><init>(Ljava/lang/String;IB)V

    sput-object v4, Loq0;->b:Loq0;

    new-instance v5, Loq0;

    const/4 v6, 0x5

    const/16 v7, -0x7f

    const-string v8, "ECHO_REPLY"

    invoke-direct {v5, v8, v6, v7}, Loq0;-><init>(Ljava/lang/String;IB)V

    filled-new-array/range {v0 .. v5}, [Loq0;

    move-result-object v0

    sput-object v0, Loq0;->c:[Loq0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IB)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-byte p3, p0, Loq0;->a:B

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Loq0;
    .locals 1

    const-class v0, Loq0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Loq0;

    return-object p0
.end method

.method public static values()[Loq0;
    .locals 1

    sget-object v0, Loq0;->c:[Loq0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Loq0;

    return-object v0
.end method
