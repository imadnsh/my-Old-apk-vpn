.class public final enum LxA0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final synthetic b:[LxA0;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LxA0;

    const-string v1, "Configurable"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, LxA0;-><init>(Ljava/lang/String;II)V

    new-instance v1, LxA0;

    const-string v2, "Enumerable"

    const/4 v4, 0x2

    invoke-direct {v1, v2, v3, v4}, LxA0;-><init>(Ljava/lang/String;II)V

    new-instance v2, LxA0;

    const-string v3, "Writable"

    const/4 v5, 0x4

    invoke-direct {v2, v3, v4, v5}, LxA0;-><init>(Ljava/lang/String;II)V

    filled-new-array {v0, v1, v2}, [LxA0;

    move-result-object v0

    sput-object v0, LxA0;->b:[LxA0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LxA0;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LxA0;
    .locals 1

    const-class v0, LxA0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LxA0;

    return-object p0
.end method

.method public static values()[LxA0;
    .locals 1

    sget-object v0, LxA0;->b:[LxA0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LxA0;

    return-object v0
.end method
