.class public final enum LWg2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LWg2;

.field public static final enum c:LWg2;

.field public static final enum d:LWg2;

.field public static final synthetic e:[LWg2;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LWg2;

    const/4 v1, 0x0

    const-string v2, "in"

    const-string v3, "IN"

    invoke-direct {v0, v3, v1, v2}, LWg2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LWg2;->b:LWg2;

    new-instance v1, LWg2;

    const/4 v2, 0x1

    const-string v3, "out"

    const-string v4, "OUT"

    invoke-direct {v1, v4, v2, v3}, LWg2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LWg2;->c:LWg2;

    new-instance v2, LWg2;

    const/4 v3, 0x2

    const-string v4, ""

    const-string v5, "INV"

    invoke-direct {v2, v5, v3, v4}, LWg2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LWg2;->d:LWg2;

    filled-new-array {v0, v1, v2}, [LWg2;

    move-result-object v0

    sput-object v0, LWg2;->e:[LWg2;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LWg2;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LWg2;
    .locals 1

    const-class v0, LWg2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LWg2;

    return-object p0
.end method

.method public static values()[LWg2;
    .locals 1

    sget-object v0, LWg2;->e:[LWg2;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LWg2;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LWg2;->a:Ljava/lang/String;

    return-object v0
.end method
