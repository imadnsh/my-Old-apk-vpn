.class public final enum LQH;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LQH;

.field public static final enum b:LQH;

.field public static final synthetic c:[LQH;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LQH;

    const-string v1, "ENCRYPT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQH;->a:LQH;

    new-instance v1, LQH;

    const-string v2, "DECRYPT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LQH;->b:LQH;

    filled-new-array {v0, v1}, [LQH;

    move-result-object v0

    sput-object v0, LQH;->c:[LQH;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LQH;
    .locals 1

    const-class v0, LQH;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LQH;

    return-object p0
.end method

.method public static values()[LQH;
    .locals 1

    sget-object v0, LQH;->c:[LQH;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LQH;

    return-object v0
.end method
