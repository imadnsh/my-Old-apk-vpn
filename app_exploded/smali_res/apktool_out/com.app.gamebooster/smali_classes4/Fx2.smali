.class public final LFx2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public final synthetic d:Landroid/content/Context;

.field public final synthetic e:Ljava/util/ArrayList;

.field public final synthetic f:Ljava/util/HashMap;

.field public final synthetic g:Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;

.field public final synthetic h:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/ArrayList;Ljava/util/HashMap;Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;Ljava/util/HashMap;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFx2;->d:Landroid/content/Context;

    iput-object p2, p0, LFx2;->e:Ljava/util/ArrayList;

    iput-object p3, p0, LFx2;->f:Ljava/util/HashMap;

    iput-object p4, p0, LFx2;->g:Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;

    iput-object p5, p0, LFx2;->h:Ljava/util/HashMap;

    const-string p1, ""

    iput-object p1, p0, LFx2;->a:Ljava/lang/String;

    iput-object p1, p0, LFx2;->b:Ljava/lang/String;

    const/4 p1, 0x0

    iput-object p1, p0, LFx2;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    invoke-static {}, Landroid/os/Looper;->prepare()V

    new-instance v0, LSj1;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LSj1;-><init>(Ljava/lang/Object;I)V

    sput-object v0, LRx2;->d:LSj1;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LFx2;->d:Landroid/content/Context;

    invoke-static {v0}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v0

    sget-object v1, LRx2;->d:LSj1;

    const/16 v2, 0x101

    invoke-virtual {v0, v1, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {}, Landroid/os/Looper;->loop()V

    return-void
.end method
