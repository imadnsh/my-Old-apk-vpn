.class public final enum LYy0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LYy0;

.field public static final enum b:LYy0;

.field public static final synthetic c:[LYy0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LYy0;

    const-string v1, "Width"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LYy0;->a:LYy0;

    new-instance v1, LYy0;

    const-string v2, "Height"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LYy0;->b:LYy0;

    filled-new-array {v0, v1}, [LYy0;

    move-result-object v0

    sput-object v0, LYy0;->c:[LYy0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LYy0;
    .locals 1

    const-class v0, LYy0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LYy0;

    return-object p0
.end method

.method public static values()[LYy0;
    .locals 1

    sget-object v0, LYy0;->c:[LYy0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LYy0;

    return-object v0
.end method
