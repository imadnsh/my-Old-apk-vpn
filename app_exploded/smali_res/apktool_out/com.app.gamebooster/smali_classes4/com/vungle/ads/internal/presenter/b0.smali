.class public final Lcom/vungle/ads/internal/presenter/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lcom/vungle/ads/internal/presenter/c0;

.field public final c:Lcom/vungle/ads/internal/model/m0;

.field public final d:Lcom/vungle/ads/internal/platform/f;

.field public e:Ljava/lang/Long;

.field public f:Lcom/vungle/ads/internal/presenter/a;

.field public final g:Lkotlin/Lazy;

.field public h:Landroid/app/AlertDialog;

.field public final i:Lkotlin/Lazy;

.field public final j:Ljava/util/LinkedHashMap;

.field public final k:Ljava/util/Map;

.field public final l:Ljava/util/LinkedHashMap;

.field public final m:Ljava/util/Map;

.field public n:Lcom/vungle/ads/internal/omsdk/b;

.field public o:Lcom/vungle/ads/internal/embeddedbrowser/o;

.field public p:Lcom/vungle/ads/internal/r0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/vungle/ads/internal/r1;Lcom/vungle/ads/internal/model/m0;Lcom/vungle/ads/internal/platform/f;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegate"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "advertisement"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platform"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/b0;->b:Lcom/vungle/ads/internal/presenter/c0;

    iput-object p3, p0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    iput-object p4, p0, Lcom/vungle/ads/internal/presenter/b0;->d:Lcom/vungle/ads/internal/platform/f;

    sget-object p2, LOM0;->a:LOM0;

    new-instance p4, Lcom/vungle/ads/internal/presenter/a0;

    invoke-direct {p4, p1}, Lcom/vungle/ads/internal/presenter/a0;-><init>(Landroid/content/Context;)V

    invoke-static {p2, p4}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/b0;->g:Lkotlin/Lazy;

    new-instance p2, Lcom/vungle/ads/internal/presenter/w;

    invoke-direct {p2, p0}, Lcom/vungle/ads/internal/presenter/w;-><init>(Lcom/vungle/ads/internal/presenter/b0;)V

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p2

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/b0;->i:Lkotlin/Lazy;

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/b0;->j:Ljava/util/LinkedHashMap;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance p4, Lkotlin/Pair;

    const-string v0, "video.mute"

    invoke-direct {p4, v0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v1, "video.unmute"

    invoke-direct {v0, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {p4, v0}, [Lkotlin/Pair;

    move-result-object p4

    invoke-static {p4}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p4

    iput-object p4, p0, Lcom/vungle/ads/internal/presenter/b0;->k:Ljava/util/Map;

    new-instance p4, Ljava/util/LinkedHashMap;

    invoke-direct {p4}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p4, p0, Lcom/vungle/ads/internal/presenter/b0;->l:Ljava/util/LinkedHashMap;

    const/16 p4, 0x8

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p4, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 p4, 0x9

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p4, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 p4, 0xa

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, p4, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1, v2}, [Lkotlin/Pair;

    move-result-object p2

    invoke-static {p2}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p2

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/b0;->m:Ljava/util/Map;

    sget-object p2, Lcom/vungle/ads/internal/embeddedbrowser/o;->a:Lcom/vungle/ads/internal/embeddedbrowser/o;

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/b0;->o:Lcom/vungle/ads/internal/embeddedbrowser/o;

    new-instance p2, Lcom/vungle/ads/internal/r0;

    invoke-direct {p2, p1, p3}, Lcom/vungle/ads/internal/r0;-><init>(Landroid/content/Context;Lcom/vungle/ads/internal/model/m0;)V

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/b0;->p:Lcom/vungle/ads/internal/r0;

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/presenter/b0;Landroid/content/DialogInterface;)V
    .locals 0

    const-string p1, "this$0"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 101
    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->h:Landroid/app/AlertDialog;

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/presenter/b0;Landroid/content/DialogInterface;I)V
    .locals 1

    const-string p1, "this$0"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, -0x2

    if-eq p2, p1, :cond_1

    const/4 p1, -0x1

    if-eq p2, p1, :cond_0

    .line 94
    const-string p1, "opted_out_by_timeout"

    goto :goto_0

    .line 95
    :cond_0
    sget-object p1, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->OPT_IN:Lcom/vungle/ads/internal/privacy/PrivacyConsent;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->getValue()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 96
    :cond_1
    sget-object p1, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->OPT_OUT:Lcom/vungle/ads/internal/privacy/PrivacyConsent;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->getValue()Ljava/lang/String;

    move-result-object p1

    .line 97
    :goto_0
    sget-object p2, Lcom/vungle/ads/internal/privacy/PrivacyManager;->INSTANCE:Lcom/vungle/ads/internal/privacy/PrivacyManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "vungle_modal"

    const/4 v0, 0x0

    invoke-static {p1, p2, v0}, Lcom/vungle/ads/internal/privacy/PrivacyManager;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    sget-object p1, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->m()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-static {}, Lcom/vungle/ads/internal/privacy/PrivacyManager;->b()Ljava/lang/String;

    move-result-object p1

    const-string p2, "unknown"

    .line 99
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 100
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->d()V

    :cond_2
    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/presenter/b0;)Z
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    .line 3
    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/m0;->k()Lcom/vungle/ads/internal/model/i;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 4
    iget-object p0, p0, Lcom/vungle/ads/internal/model/i;->D:Ljava/util/List;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final a()Lcom/vungle/ads/internal/util/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->i:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/util/u;

    return-object v0
.end method

.method public final a(ILjava/util/Map;)V
    .locals 4

    .line 111
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "onOMEvent: event="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " value="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "NativeAdPresenter"

    invoke-static {v1, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->m:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->l:Ljava/util/LinkedHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 113
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Ignore this already fired om event: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 114
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 115
    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/b0;->l:Ljava/util/LinkedHashMap;

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_4

    .line 116
    :pswitch_0
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/vungle/ads/internal/omsdk/b;->a()V

    return-void

    .line 117
    :pswitch_1
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p1, :cond_7

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lcom/vungle/ads/internal/omsdk/b;->a(Z)V

    return-void

    .line 118
    :pswitch_2
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p1, :cond_7

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Lcom/vungle/ads/internal/omsdk/b;->a(Z)V

    return-void

    .line 119
    :pswitch_3
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/vungle/ads/internal/omsdk/b;->e()V

    return-void

    .line 120
    :pswitch_4
    iget-object p2, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p2, :cond_7

    invoke-virtual {p2, p1}, Lcom/vungle/ads/internal/omsdk/b;->a(I)V

    return-void

    :pswitch_5
    const/4 p1, 0x0

    if-eqz p2, :cond_1

    .line 121
    const-string v0, "OM_KEY_DURATION"

    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, p1

    :goto_0
    instance-of v1, v0, Ljava/lang/Number;

    if-eqz v1, :cond_2

    check-cast v0, Ljava/lang/Number;

    goto :goto_1

    :cond_2
    move-object v0, p1

    :goto_1
    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    goto :goto_2

    :cond_3
    move v0, v1

    :goto_2
    if-eqz p2, :cond_4

    .line 122
    const-string v2, "OM_KEY_VOLUME"

    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_3

    :cond_4
    move-object p2, p1

    :goto_3
    instance-of v2, p2, Ljava/lang/Number;

    if-eqz v2, :cond_5

    move-object p1, p2

    check-cast p1, Ljava/lang/Number;

    :cond_5
    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    .line 123
    :cond_6
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p1, :cond_7

    invoke-virtual {p1, v0, v1}, Lcom/vungle/ads/internal/omsdk/b;->a(FF)V

    return-void

    .line 124
    :pswitch_6
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/vungle/ads/internal/omsdk/b;->b()V

    return-void

    .line 125
    :pswitch_7
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/vungle/ads/internal/omsdk/b;->c()V

    return-void

    .line 126
    :pswitch_8
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/vungle/ads/internal/omsdk/b;->d()V

    :cond_7
    :goto_4
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final a(Landroid/view/MotionEvent;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 92
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "NativeAdPresenter"

    const-string v1, "user interaction on Native ad"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 93
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->p:Lcom/vungle/ads/internal/r0;

    invoke-virtual {v0, p1}, Lcom/vungle/ads/internal/r0;->a(Landroid/view/MotionEvent;)V

    :cond_0
    return-void
.end method

.method public final a(Landroid/view/View;Ljava/lang/String;)V
    .locals 3

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "omSdkData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->z()Z

    move-result v0

    .line 103
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_0

    if-eqz v0, :cond_0

    .line 104
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->a:Landroid/content/Context;

    .line 105
    sget-object v1, LOM0;->a:LOM0;

    new-instance v2, Lcom/vungle/ads/internal/presenter/v;

    invoke-direct {v2, v0}, Lcom/vungle/ads/internal/presenter/v;-><init>(Landroid/content/Context;)V

    invoke-static {v1, v2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    .line 106
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/omsdk/c;

    .line 107
    invoke-virtual {v0}, Lcom/vungle/ads/internal/omsdk/c;->a()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 108
    new-instance v1, Lcom/vungle/ads/internal/omsdk/b;

    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/b0;->b:Lcom/vungle/ads/internal/presenter/c0;

    check-cast v2, Lcom/vungle/ads/internal/r1;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/r1;->s()Z

    move-result v2

    invoke-direct {v1, p2, v0, v2}, Lcom/vungle/ads/internal/omsdk/b;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 109
    invoke-virtual {v1, p1}, Lcom/vungle/ads/internal/omsdk/b;->a(Landroid/view/View;)V

    .line 110
    iput-object v1, p0, Lcom/vungle/ads/internal/presenter/b0;->n:Lcom/vungle/ads/internal/omsdk/b;

    :cond_0
    return-void
.end method

.method public final a(Lcom/vungle/ads/internal/presenter/a;)V
    .locals 0

    .line 5
    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/b0;->f:Lcom/vungle/ads/internal/presenter/a;

    return-void
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 14

    move-object v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    const-string v3, "action"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-boolean v3, Lcom/vungle/ads/internal/util/w;->a:Z

    .line 7
    const-string v3, "processCommand: action="

    const-string v4, " event="

    const-string v5, " value="

    invoke-static {v3, p1, v4, v1, v5}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 8
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "NativeAdPresenter"

    invoke-static {v4, v3}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v6, -0x1e7a3222

    const-string v7, "adLeftApplication"

    const-string v8, "open"

    const/4 v9, 0x4

    if-eq v3, v6, :cond_16

    const v6, 0x366baf

    const-string v10, "cta_url"

    const-string v11, "clickUrl"

    const-string v12, "tpat"

    const/4 v13, 0x0

    if-eq v3, v6, :cond_6

    const v1, 0x551ac888

    if-eq v3, v1, :cond_0

    goto/16 :goto_6

    :cond_0
    const-string v1, "download"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_6

    .line 10
    :cond_1
    invoke-virtual {p0, v12, v11, v13}, Lcom/vungle/ads/internal/presenter/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, v12, v10, v2}, Lcom/vungle/ads/internal/presenter/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->c()Lcom/vungle/ads/internal/model/i;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/i;->a()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_2
    move-object v0, v13

    .line 13
    :goto_0
    new-instance v4, Lcom/vungle/ads/internal/presenter/z;

    invoke-direct {v4, p0, v0}, Lcom/vungle/ads/internal/presenter/z;-><init>(Lcom/vungle/ads/internal/presenter/b0;Ljava/lang/String;)V

    .line 14
    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/m0;->c()Lcom/vungle/ads/internal/model/i;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/i;->b()Ljava/util/List;

    move-result-object v13

    :cond_3
    const/4 v1, 0x0

    .line 15
    invoke-static {v13, v1}, Lcom/vungle/ads/internal/embeddedbrowser/e0;->a(Ljava/util/List;I)Lcom/vungle/ads/internal/embeddedbrowser/d0;

    move-result-object v3

    .line 16
    sget-object v1, Lcom/vungle/ads/internal/embeddedbrowser/c0;->a:Lcom/vungle/ads/internal/embeddedbrowser/c0;

    invoke-static {v3, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    move-object v2, v0

    .line 17
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->a:Landroid/content/Context;

    move-object v6, v4

    .line 18
    sget-object v4, Lcom/vungle/ads/internal/embeddedbrowser/f0;->c:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    .line 19
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v5

    .line 20
    iget-object v7, p0, Lcom/vungle/ads/internal/presenter/b0;->o:Lcom/vungle/ads/internal/embeddedbrowser/o;

    .line 21
    new-instance v9, Lcom/vungle/ads/internal/presenter/x;

    invoke-direct {v9, p0}, Lcom/vungle/ads/internal/presenter/x;-><init>(Lcom/vungle/ads/internal/presenter/b0;)V

    new-instance v10, Lcom/vungle/ads/internal/presenter/y;

    invoke-direct {v10, p0}, Lcom/vungle/ads/internal/presenter/y;-><init>(Lcom/vungle/ads/internal/presenter/b0;)V

    move-object v8, p0

    move-object/from16 v1, p3

    invoke-static/range {v0 .. v10}, Lcom/vungle/ads/internal/embeddedbrowser/h;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/d0;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;Lcom/vungle/ads/internal/embeddedbrowser/o;Ljava/lang/Object;Lte0;Lte0;)V

    return-void

    :cond_4
    move-object v2, v0

    move-object v6, v4

    .line 22
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->a:Landroid/content/Context;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v3

    const/4 v5, 0x0

    const/16 v6, 0x20

    move-object v1, v2

    move-object v2, v0

    move-object v0, v1

    move-object/from16 v1, p3

    .line 23
    invoke-static/range {v0 .. v6}, Lcom/vungle/ads/internal/util/n;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;ZI)Z

    move-result v0

    .line 24
    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/b0;->f:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v1, :cond_5

    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/b0;->b:Lcom/vungle/ads/internal/presenter/c0;

    check-cast v2, Lcom/vungle/ads/internal/r1;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/r1;->p()Ljava/lang/String;

    move-result-object v2

    const-string v3, "adClick"

    invoke-virtual {v1, v8, v3, v2}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    if-eqz v0, :cond_1a

    .line 25
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->f:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_1a

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/b0;->b:Lcom/vungle/ads/internal/presenter/c0;

    check-cast v1, Lcom/vungle/ads/internal/r1;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/r1;->p()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v8, v7, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 26
    :cond_6
    invoke-virtual {p1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto/16 :goto_6

    :cond_7
    if-eqz v1, :cond_15

    .line 27
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_8

    goto/16 :goto_5

    .line 28
    :cond_8
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->k:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->j:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Ignore this already fired TPAT: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 30
    :cond_9
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->j:Ljava/util/LinkedHashMap;

    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v3, -0x7eb6e6b6

    const-string v4, "checkpoint.0"

    if-eq v0, v3, :cond_f

    const v3, -0x2c912447

    if-eq v0, v3, :cond_d

    const v3, 0x407eeec0

    if-eq v0, v3, :cond_a

    goto :goto_1

    :cond_a
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_1

    :cond_b
    if-eqz v2, :cond_c

    .line 32
    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_2

    :cond_c
    move-object v0, v13

    goto :goto_2

    .line 33
    :cond_d
    const-string v0, "video.length"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    goto :goto_1

    .line 34
    :cond_e
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    invoke-static {v0, v1, v2, v9}, Lcom/vungle/ads/internal/model/m0;->a(Lcom/vungle/ads/internal/model/m0;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;

    move-result-object v0

    goto :goto_2

    .line 35
    :cond_f
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    .line 36
    :goto_1
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    const/4 v3, 0x6

    invoke-static {v0, v1, v13, v3}, Lcom/vungle/ads/internal/model/m0;->a(Lcom/vungle/ads/internal/model/m0;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;

    move-result-object v0

    goto :goto_2

    .line 37
    :cond_10
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    .line 38
    iget-object v3, p0, Lcom/vungle/ads/internal/presenter/b0;->d:Lcom/vungle/ads/internal/platform/f;

    check-cast v3, Lcom/vungle/ads/internal/platform/c;

    invoke-virtual {v3}, Lcom/vungle/ads/internal/platform/c;->e()Ljava/lang/String;

    move-result-object v3

    .line 39
    iget-object v6, p0, Lcom/vungle/ads/internal/presenter/b0;->d:Lcom/vungle/ads/internal/platform/f;

    check-cast v6, Lcom/vungle/ads/internal/platform/c;

    invoke-virtual {v6}, Lcom/vungle/ads/internal/platform/c;->k()F

    move-result v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v6

    .line 40
    invoke-virtual {v0, v1, v3, v6}, Lcom/vungle/ads/internal/model/m0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    :goto_2
    if-eqz v0, :cond_12

    .line 41
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_11

    goto :goto_4

    .line 42
    :cond_11
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_13

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 43
    new-instance v3, Lcom/vungle/ads/internal/network/p;

    invoke-direct {v3, v2}, Lcom/vungle/ads/internal/network/p;-><init>(Ljava/lang/String;)V

    .line 44
    invoke-virtual {v3, v1}, Lcom/vungle/ads/internal/network/p;->b(Ljava/lang/String;)Lcom/vungle/ads/internal/network/p;

    move-result-object v2

    .line 45
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/vungle/ads/internal/network/p;->a(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/internal/network/p;

    move-result-object v2

    .line 46
    invoke-virtual {v2}, Lcom/vungle/ads/internal/network/p;->a()Lcom/vungle/ads/internal/network/q;

    move-result-object v2

    .line 47
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->b()Lcom/vungle/ads/internal/network/r;

    move-result-object v3

    invoke-static {v3, v2}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/r;Lcom/vungle/ads/internal/network/q;)V

    goto :goto_3

    .line 48
    :cond_12
    :goto_4
    new-instance v0, Lcom/vungle/ads/TpatError;

    .line 49
    sget-object v3, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->INVALID_TPAT_KEY:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 50
    const-string v6, "Empty urls for tpat: "

    .line 51
    invoke-static {v6, v1, v5, v2}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 52
    invoke-direct {v0, v3, v2}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 53
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    .line 54
    :cond_13
    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    .line 55
    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 56
    new-instance v2, Lcom/vungle/ads/internal/m2;

    sget-object v3, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_START_EVENT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v2, v3}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    .line 57
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v3

    .line 58
    invoke-static {v0, v2, v3, v9}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;I)V

    .line 59
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->f:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_14

    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/b0;->b:Lcom/vungle/ads/internal/presenter/c0;

    check-cast v2, Lcom/vungle/ads/internal/r1;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/r1;->p()Ljava/lang/String;

    move-result-object v2

    const-string v3, "adViewed"

    invoke-virtual {v0, v3, v13, v2}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    :cond_14
    invoke-virtual {v1, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 61
    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 62
    new-instance v1, Lcom/vungle/ads/internal/m2;

    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_CLICK_EVENT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v1, v2}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    .line 63
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    .line 64
    invoke-static {v0, v1, v2, v9}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;I)V

    return-void

    .line 65
    :cond_15
    :goto_5
    new-instance v0, Lcom/vungle/ads/TpatError;

    .line 66
    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMPTY_TPAT_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 67
    const-string v2, "Empty tpat key"

    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 68
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    return-void

    .line 69
    :cond_16
    const-string v1, "openPrivacy"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    .line 70
    :goto_6
    const-string v1, "Unknown native ad action: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 71
    :cond_17
    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 72
    new-instance v1, Lcom/vungle/ads/internal/m2;

    sget-object v3, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->PRIVACY_URL_OPENED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v1, v3}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    .line 73
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v3

    .line 74
    invoke-static {v0, v1, v3, v9}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;I)V

    if-eqz v2, :cond_1a

    .line 75
    invoke-static {v2}, Lcom/vungle/ads/internal/util/p;->a(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_18

    .line 76
    new-instance v0, Lcom/vungle/ads/PrivacyUrlError;

    invoke-direct {v0, v2}, Lcom/vungle/ads/PrivacyUrlError;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    return-void

    .line 77
    :cond_18
    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/b0;->a:Landroid/content/Context;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v3

    const/4 v5, 0x0

    const/16 v6, 0x30

    const/4 v0, 0x0

    const/4 v4, 0x0

    move-object/from16 v1, p3

    invoke-static/range {v0 .. v6}, Lcom/vungle/ads/internal/util/n;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;ZI)Z

    move-result v0

    if-eqz v0, :cond_19

    .line 78
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->f:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_1a

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/b0;->b:Lcom/vungle/ads/internal/presenter/c0;

    check-cast v1, Lcom/vungle/ads/internal/r1;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/r1;->p()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v8, v7, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 79
    :cond_19
    new-instance v0, Lcom/vungle/ads/PrivacyUrlError;

    invoke-direct {v0, v1}, Lcom/vungle/ads/PrivacyUrlError;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    :cond_1a
    return-void
.end method

.method public final b()Lcom/vungle/ads/internal/network/r;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->g:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/network/r;

    return-object v0
.end method

.method public final c()V
    .locals 4

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->m()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/vungle/ads/internal/privacy/PrivacyManager;->INSTANCE:Lcom/vungle/ads/internal/privacy/PrivacyManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/privacy/PrivacyManager;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "unknown"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/b0;->d()V

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->f:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/b0;->b:Lcom/vungle/ads/internal/presenter/c0;

    check-cast v1, Lcom/vungle/ads/internal/r1;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/r1;->p()Ljava/lang/String;

    move-result-object v1

    const-string v2, "start"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->e:Ljava/lang/Long;

    return-void
.end method

.method public final d()V
    .locals 10

    sget-object v0, Lcom/vungle/ads/internal/privacy/PrivacyManager;->INSTANCE:Lcom/vungle/ads/internal/privacy/PrivacyManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "vungle_modal"

    const/4 v1, 0x0

    const-string v2, "opted_out_by_timeout"

    invoke-static {v2, v0, v1}, Lcom/vungle/ads/internal/privacy/PrivacyManager;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->a:Landroid/content/Context;

    instance-of v0, v0, Landroid/app/Activity;

    if-nez v0, :cond_0

    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "NativeAdPresenter"

    const-string v1, "We can not show GDPR dialog with application context."

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    new-instance v0, Ldi0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Ldi0;-><init>(Ljava/lang/Object;I)V

    sget-object v2, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->l()Ljava/lang/String;

    move-result-object v2

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->k()Ljava/lang/String;

    move-result-object v3

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->i()Ljava/lang/String;

    move-result-object v4

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->j()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Landroid/app/AlertDialog$Builder;

    new-instance v7, Landroid/view/ContextThemeWrapper;

    iget-object v8, p0, Lcom/vungle/ads/internal/presenter/b0;->a:Landroid/content/Context;

    move-object v9, v8

    check-cast v9, Landroid/app/Activity;

    invoke-virtual {v9}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v9

    iget v9, v9, Landroid/content/pm/ApplicationInfo;->theme:I

    invoke-direct {v7, v8, v9}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    invoke-direct {v6, v7}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v6, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    :cond_2
    :goto_0
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v6, v3}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    :cond_4
    :goto_1
    invoke-virtual {v6, v4, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v6, v5, v0}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    const/4 v0, 0x0

    invoke-virtual {v6, v0}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v6}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    new-instance v2, Lnw2;

    invoke-direct {v2, p0, v1}, Lnw2;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    iput-object v0, p0, Lcom/vungle/ads/internal/presenter/b0;->h:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method
