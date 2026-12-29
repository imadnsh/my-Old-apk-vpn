.class public final enum LA20;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LA20;

.field public static final enum b:LA20;

.field public static final enum c:LA20;

.field public static final enum d:LA20;

.field public static final enum e:LA20;

.field public static final enum f:LA20;

.field public static final enum g:LA20;

.field public static final enum h:LA20;

.field public static final synthetic i:[LA20;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, LA20;

    const-string v1, "MODULE_CREATE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LA20;->a:LA20;

    new-instance v1, LA20;

    const-string v2, "MODULE_DESTROY"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LA20;->b:LA20;

    new-instance v2, LA20;

    const-string v3, "ACTIVITY_ENTERS_FOREGROUND"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LA20;->c:LA20;

    new-instance v3, LA20;

    const-string v4, "ACTIVITY_ENTERS_BACKGROUND"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LA20;->d:LA20;

    new-instance v4, LA20;

    const-string v5, "ACTIVITY_DESTROYS"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LA20;->e:LA20;

    new-instance v5, LA20;

    const-string v6, "ON_NEW_INTENT"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LA20;->f:LA20;

    new-instance v6, LA20;

    const-string v7, "ON_ACTIVITY_RESULT"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, LA20;->g:LA20;

    new-instance v7, LA20;

    const-string v8, "ON_USER_LEAVES_ACTIVITY"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v7, LA20;->h:LA20;

    filled-new-array/range {v0 .. v7}, [LA20;

    move-result-object v0

    sput-object v0, LA20;->i:[LA20;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LA20;
    .locals 1

    const-class v0, LA20;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LA20;

    return-object p0
.end method

.method public static values()[LA20;
    .locals 1

    sget-object v0, LA20;->i:[LA20;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LA20;

    return-object v0
.end method
