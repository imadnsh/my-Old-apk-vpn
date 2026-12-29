.class public final Lzf0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lzf0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lzf0;

    invoke-direct {v0}, Lzf0;-><init>()V

    sput-object v0, Lzf0;->a:Lzf0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroid/app/Activity;Lorg/json/JSONObject;)Lyf0;
    .locals 3

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LIc1;

    invoke-direct {v0, p0, p1}, LIc1;-><init>(Landroid/content/Context;Lorg/json/JSONObject;)V

    new-instance p1, Lyf0;

    invoke-virtual {v0}, LIc1;->a()Landroid/net/Uri;

    move-result-object v1

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    sget-object v2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lcom/onesignal/common/AndroidUtils;->h(Landroid/net/Uri;)Landroid/content/Intent;

    move-result-object v1

    :goto_0
    sget-object v2, LHc1;->a:LHc1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v0, LIc1;->a:Landroid/content/Context;

    invoke-static {v2}, LHc1;->a(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, LIc1;->a()Landroid/net/Uri;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-direct {p1, p0, v1, v0}, Lyf0;-><init>(Landroid/content/Context;Landroid/content/Intent;Z)V

    return-object p1
.end method
