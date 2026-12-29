.class public final enum Ljq0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final synthetic c:[Ljq0;

.field public static final synthetic d:Lv10;


# instance fields
.field public final a:B

.field public final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Ljq0;

    const/4 v1, 0x0

    const-string v2, "Wrong header field"

    const-string v3, "ERRONEOUS_HEADER_FIELD"

    invoke-direct {v0, v3, v1, v1, v2}, Ljq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v1, Ljq0;

    const/4 v2, 0x1

    const-string v3, "Unknown header"

    const-string v4, "UNRECOGNIZED_NEXT_HEADER"

    invoke-direct {v1, v4, v2, v2, v3}, Ljq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    new-instance v2, Ljq0;

    const/4 v3, 0x2

    const-string v4, "Unknown option"

    const-string v5, "UNRECOGNIZED_IPV6_OPTION"

    invoke-direct {v2, v5, v3, v3, v4}, Ljq0;-><init>(Ljava/lang/String;IBLjava/lang/String;)V

    filled-new-array {v0, v1, v2}, [Ljq0;

    move-result-object v0

    sput-object v0, Ljq0;->c:[Ljq0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Ljq0;->d:Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IBLjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-byte p3, p0, Ljq0;->a:B

    iput-object p4, p0, Ljq0;->b:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ljq0;
    .locals 1

    const-class v0, Ljq0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ljq0;

    return-object p0
.end method

.method public static values()[Ljq0;
    .locals 1

    sget-object v0, Ljq0;->c:[Ljq0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljq0;

    return-object v0
.end method
