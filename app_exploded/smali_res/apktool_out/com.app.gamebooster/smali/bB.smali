.class public final LbB;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LbB;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LbB;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LbB;->a:LbB;

    return-void
.end method


# virtual methods
.method public final a(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/app/Activity;->getOnBackInvokedDispatcher()Landroid/window/OnBackInvokedDispatcher;

    move-result-object p1

    const-string v0, "activity.getOnBackInvokedDispatcher()"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
