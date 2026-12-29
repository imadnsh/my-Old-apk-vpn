.class public final LBZ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/PopupWindow$OnDismissListener;


# instance fields
.field public final synthetic a:LCZ0;


# direct methods
.method public constructor <init>(LCZ0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBZ0;->a:LCZ0;

    return-void
.end method


# virtual methods
.method public final onDismiss()V
    .locals 1

    iget-object v0, p0, LBZ0;->a:LCZ0;

    invoke-virtual {v0}, LCZ0;->c()V

    return-void
.end method
