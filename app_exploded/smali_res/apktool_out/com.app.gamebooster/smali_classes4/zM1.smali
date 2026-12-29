.class public final enum LzM1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LzM1;

.field public static final enum b:LzM1;

.field public static final synthetic c:[LzM1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LzM1;

    const-string v1, "PUSH"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LzM1;->a:LzM1;

    new-instance v1, LzM1;

    const-string v2, "POP"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LzM1;->b:LzM1;

    filled-new-array {v0, v1}, [LzM1;

    move-result-object v0

    sput-object v0, LzM1;->c:[LzM1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LzM1;
    .locals 1

    const-class v0, LzM1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LzM1;

    return-object p0
.end method

.method public static values()[LzM1;
    .locals 1

    sget-object v0, LzM1;->c:[LzM1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LzM1;

    return-object v0
.end method
