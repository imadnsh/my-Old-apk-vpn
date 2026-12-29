.class public final enum LB20;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LB20;

.field public static final enum c:LB20;

.field public static final synthetic d:[LB20;

.field public static final synthetic e:Lv10;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LB20;

    const/4 v1, 0x0

    const-string v2, "startObserving"

    const-string v3, "StartObserving"

    invoke-direct {v0, v3, v1, v2}, LB20;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LB20;->b:LB20;

    new-instance v1, LB20;

    const/4 v2, 0x1

    const-string v3, "stopObserving"

    const-string v4, "StopObserving"

    invoke-direct {v1, v4, v2, v3}, LB20;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LB20;->c:LB20;

    filled-new-array {v0, v1}, [LB20;

    move-result-object v0

    sput-object v0, LB20;->d:[LB20;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LB20;->e:Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LB20;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LB20;
    .locals 1

    const-class v0, LB20;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LB20;

    return-object p0
.end method

.method public static values()[LB20;
    .locals 1

    sget-object v0, LB20;->d:[LB20;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LB20;

    return-object v0
.end method
