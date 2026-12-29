.class public final enum LRl2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum c:LRl2;

.field public static final enum d:LRl2;

.field public static final enum e:LRl2;

.field public static final synthetic f:[LRl2;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LRl2;

    const-string v1, "INVARIANT"

    const/4 v2, 0x0

    const-string v3, ""

    const/4 v4, 0x1

    invoke-direct {v0, v1, v2, v3, v4}, LRl2;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    sput-object v0, LRl2;->c:LRl2;

    new-instance v1, LRl2;

    const-string v3, "IN_VARIANCE"

    const-string v5, "in"

    invoke-direct {v1, v3, v4, v5, v2}, LRl2;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    sput-object v1, LRl2;->d:LRl2;

    new-instance v2, LRl2;

    const/4 v3, 0x2

    const-string v5, "out"

    const-string v6, "OUT_VARIANCE"

    invoke-direct {v2, v6, v3, v5, v4}, LRl2;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    sput-object v2, LRl2;->e:LRl2;

    filled-new-array {v0, v1, v2}, [LRl2;

    move-result-object v0

    sput-object v0, LRl2;->f:[LRl2;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Z)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LRl2;->a:Ljava/lang/String;

    iput-boolean p4, p0, LRl2;->b:Z

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LRl2;
    .locals 1

    const-class v0, LRl2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LRl2;

    return-object p0
.end method

.method public static values()[LRl2;
    .locals 1

    sget-object v0, LRl2;->f:[LRl2;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LRl2;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LRl2;->a:Ljava/lang/String;

    return-object v0
.end method
