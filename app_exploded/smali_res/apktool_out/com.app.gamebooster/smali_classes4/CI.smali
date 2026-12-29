.class public final LCI;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/net/Uri;

.field public final synthetic c:Z

.field public final synthetic d:Landroid/os/Bundle;

.field public final synthetic e:LFI;


# direct methods
.method public constructor <init>(LFI;ILandroid/net/Uri;ZLandroid/os/Bundle;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCI;->e:LFI;

    iput p2, p0, LCI;->a:I

    iput-object p3, p0, LCI;->b:Landroid/net/Uri;

    iput-boolean p4, p0, LCI;->c:Z

    iput-object p5, p0, LCI;->d:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, LCI;->e:LFI;

    iget-object v0, v0, LFI;->b:LzI;

    iget-boolean v1, p0, LCI;->c:Z

    iget-object v2, p0, LCI;->d:Landroid/os/Bundle;

    iget v3, p0, LCI;->a:I

    iget-object v4, p0, LCI;->b:Landroid/net/Uri;

    invoke-virtual {v0, v3, v4, v1, v2}, LzI;->onRelationshipValidationResult(ILandroid/net/Uri;ZLandroid/os/Bundle;)V

    return-void
.end method
