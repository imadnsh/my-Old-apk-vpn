.class public abstract LVP1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LXP1;

.field public static final b:LXP1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LXP1;

    const/4 v1, 0x0

    sget-object v2, LgK1;->C:LgK1;

    const-string v3, "TestTagsAsResourceId"

    invoke-direct {v0, v3, v1, v2}, LXP1;-><init>(Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V

    sput-object v0, LVP1;->a:LXP1;

    sget-object v0, LgK1;->B:LgK1;

    new-instance v1, LXP1;

    const/4 v2, 0x1

    const-string v3, "AccessibilityClassName"

    invoke-direct {v1, v3, v2, v0}, LXP1;-><init>(Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V

    sput-object v1, LVP1;->b:LXP1;

    return-void
.end method
