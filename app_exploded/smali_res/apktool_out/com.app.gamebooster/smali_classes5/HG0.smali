.class public final enum LHG0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LHG0;

.field public static final enum c:LHG0;

.field public static final enum d:LHG0;

.field public static final enum e:LHG0;

.field public static final synthetic f:[LHG0;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LHG0;

    const/4 v1, 0x0

    const-string v2, "topKeyboardMove"

    const-string v3, "Move"

    invoke-direct {v0, v3, v1, v2}, LHG0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LHG0;->b:LHG0;

    new-instance v1, LHG0;

    const/4 v2, 0x1

    const-string v3, "topKeyboardMoveStart"

    const-string v4, "Start"

    invoke-direct {v1, v4, v2, v3}, LHG0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LHG0;->c:LHG0;

    new-instance v2, LHG0;

    const/4 v3, 0x2

    const-string v4, "topKeyboardMoveEnd"

    const-string v5, "End"

    invoke-direct {v2, v5, v3, v4}, LHG0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LHG0;->d:LHG0;

    new-instance v3, LHG0;

    const/4 v4, 0x3

    const-string v5, "topKeyboardMoveInteractive"

    const-string v6, "Interactive"

    invoke-direct {v3, v6, v4, v5}, LHG0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LHG0;->e:LHG0;

    filled-new-array {v0, v1, v2, v3}, [LHG0;

    move-result-object v0

    sput-object v0, LHG0;->f:[LHG0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LHG0;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LHG0;
    .locals 1

    const-class v0, LHG0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LHG0;

    return-object p0
.end method

.method public static values()[LHG0;
    .locals 1

    sget-object v0, LHG0;->f:[LHG0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LHG0;

    return-object v0
.end method
