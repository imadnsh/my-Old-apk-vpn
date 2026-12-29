.class public final enum LFg1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LFg1;

.field public static final enum b:LFg1;

.field public static final synthetic c:[LFg1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LFg1;

    const-string v1, "Vertical"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LFg1;->a:LFg1;

    new-instance v1, LFg1;

    const-string v2, "Horizontal"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LFg1;->b:LFg1;

    filled-new-array {v0, v1}, [LFg1;

    move-result-object v0

    sput-object v0, LFg1;->c:[LFg1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LFg1;
    .locals 1

    const-class v0, LFg1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LFg1;

    return-object p0
.end method

.method public static values()[LFg1;
    .locals 1

    sget-object v0, LFg1;->c:[LFg1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LFg1;

    return-object v0
.end method
