.class public final LGv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEC;
.implements LPN0;


# instance fields
.field public final a:Landroidx/compose/ui/platform/AndroidComposeView;

.field public final b:LLC;

.field public c:Z

.field public d:LHN0;

.field public e:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;LLC;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGv2;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    iput-object p2, p0, LGv2;->b:LLC;

    sget-object p1, LEB;->a:LwB;

    iput-object p1, p0, LGv2;->e:Lkotlin/jvm/functions/Function2;

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;)V
    .locals 2

    new-instance v0, Le3;

    const/16 v1, 0x17

    invoke-direct {v0, v1, p0, p1}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, LGv2;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->setOnViewTreeOwnersAvailable(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final dispose()V
    .locals 3

    iget-boolean v0, p0, LGv2;->c:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LGv2;->c:Z

    iget-object v0, p0, LGv2;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a036b

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    iget-object v0, p0, LGv2;->d:LHN0;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, LHN0;->b(LWN0;)V

    :cond_0
    iget-object v0, p0, LGv2;->b:LLC;

    invoke-virtual {v0}, LLC;->dispose()V

    return-void
.end method

.method public final onStateChanged(LXN0;LEN0;)V
    .locals 0

    sget-object p1, LEN0;->ON_DESTROY:LEN0;

    if-ne p2, p1, :cond_0

    invoke-virtual {p0}, LGv2;->dispose()V

    return-void

    :cond_0
    sget-object p1, LEN0;->ON_CREATE:LEN0;

    if-ne p2, p1, :cond_1

    iget-boolean p1, p0, LGv2;->c:Z

    if-nez p1, :cond_1

    iget-object p1, p0, LGv2;->e:Lkotlin/jvm/functions/Function2;

    invoke-virtual {p0, p1}, LGv2;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_1
    return-void
.end method
