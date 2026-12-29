.class public final enum LwO0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final b:LW81;

.field public static final synthetic c:[LwO0;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LwO0;

    const/4 v1, 0x0

    const-string v2, "to top right"

    const-string v3, "TO_TOP_RIGHT"

    invoke-direct {v0, v3, v1, v2}, LwO0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v1, LwO0;

    const/4 v2, 0x1

    const-string v3, "to bottom right"

    const-string v4, "TO_BOTTOM_RIGHT"

    invoke-direct {v1, v4, v2, v3}, LwO0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v2, LwO0;

    const/4 v3, 0x2

    const-string v4, "to top left"

    const-string v5, "TO_TOP_LEFT"

    invoke-direct {v2, v5, v3, v4}, LwO0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v3, LwO0;

    const/4 v4, 0x3

    const-string v5, "to bottom left"

    const-string v6, "TO_BOTTOM_LEFT"

    invoke-direct {v3, v6, v4, v5}, LwO0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    filled-new-array {v0, v1, v2, v3}, [LwO0;

    move-result-object v0

    sput-object v0, LwO0;->c:[LwO0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, LW81;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LwO0;->b:LW81;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LwO0;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LwO0;
    .locals 1

    const-class v0, LwO0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LwO0;

    return-object p0
.end method

.method public static values()[LwO0;
    .locals 1

    sget-object v0, LwO0;->c:[LwO0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LwO0;

    return-object v0
.end method
