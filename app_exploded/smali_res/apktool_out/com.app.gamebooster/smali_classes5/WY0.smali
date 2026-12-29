.class public final enum LWY0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final synthetic b:[LWY0;

.field public static final synthetic c:Lv10;


# instance fields
.field public final a:Lw2;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LWY0;

    const-string v1, "DECLARATION"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LWY0;-><init>(Ljava/lang/String;II)V

    new-instance v1, LWY0;

    const-string v2, "FAKE_OVERRIDE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LWY0;-><init>(Ljava/lang/String;II)V

    new-instance v2, LWY0;

    const-string v3, "DELEGATION"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LWY0;-><init>(Ljava/lang/String;II)V

    new-instance v3, LWY0;

    const-string v4, "SYNTHESIZED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, LWY0;-><init>(Ljava/lang/String;II)V

    filled-new-array {v0, v1, v2, v3}, [LWY0;

    move-result-object v0

    sput-object v0, LWY0;->b:[LWY0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LWY0;->c:Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 1

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance p1, Lw2;

    sget-object p2, LT80;->p:LR80;

    const-string v0, "MEMBER_KIND"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2, p3}, Lw2;-><init>(LS80;I)V

    iput-object p1, p0, LWY0;->a:Lw2;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LWY0;
    .locals 1

    const-class v0, LWY0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LWY0;

    return-object p0
.end method

.method public static values()[LWY0;
    .locals 1

    sget-object v0, LWY0;->b:[LWY0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LWY0;

    return-object v0
.end method
