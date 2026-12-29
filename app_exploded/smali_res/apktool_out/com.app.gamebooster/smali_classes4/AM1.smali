.class public final enum LAM1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LAM1;

.field public static final enum b:LAM1;

.field public static final enum c:LAM1;

.field public static final enum d:LAM1;

.field public static final enum e:LAM1;

.field public static final enum f:LAM1;

.field public static final enum g:LAM1;

.field public static final enum h:LAM1;

.field public static final enum i:LAM1;

.field public static final synthetic j:[LAM1;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, LAM1;

    const-string v1, "DEFAULT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LAM1;->a:LAM1;

    new-instance v1, LAM1;

    const-string v2, "NONE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LAM1;->b:LAM1;

    new-instance v2, LAM1;

    const-string v3, "FADE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LAM1;->c:LAM1;

    new-instance v3, LAM1;

    const-string v4, "SLIDE_FROM_BOTTOM"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LAM1;->d:LAM1;

    new-instance v4, LAM1;

    const-string v5, "SLIDE_FROM_RIGHT"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LAM1;->e:LAM1;

    new-instance v5, LAM1;

    const-string v6, "SLIDE_FROM_LEFT"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LAM1;->f:LAM1;

    new-instance v6, LAM1;

    const-string v7, "FADE_FROM_BOTTOM"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, LAM1;->g:LAM1;

    new-instance v7, LAM1;

    const-string v8, "IOS_FROM_RIGHT"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v7, LAM1;->h:LAM1;

    new-instance v8, LAM1;

    const-string v9, "IOS_FROM_LEFT"

    const/16 v10, 0x8

    invoke-direct {v8, v9, v10}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v8, LAM1;->i:LAM1;

    filled-new-array/range {v0 .. v8}, [LAM1;

    move-result-object v0

    sput-object v0, LAM1;->j:[LAM1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LAM1;
    .locals 1

    const-class v0, LAM1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LAM1;

    return-object p0
.end method

.method public static values()[LAM1;
    .locals 1

    sget-object v0, LAM1;->j:[LAM1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LAM1;

    return-object v0
.end method
