.class public final LST;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQT;

.field public final b:F

.field public c:LRT;


# direct methods
.method public constructor <init>(LS92;LDM1;)V
    .locals 2

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "screen"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LQT;

    iget v1, p0, LST;->b:F

    invoke-direct {v0, p1, v1}, LQT;-><init>(LS92;F)V

    new-instance p1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {p1, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    new-instance p1, Lpv;

    const/4 v1, 0x3

    invoke-direct {p1, p2, v1}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iput-object v0, p0, LST;->a:LQT;

    const p1, 0x3e99999a    # 0.3f

    iput p1, p0, LST;->b:F

    return-void
.end method
