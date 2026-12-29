.class public final synthetic Lgc2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/facebook/react/modules/toast/ToastModule;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/modules/toast/ToastModule;Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgc2;->a:Lcom/facebook/react/modules/toast/ToastModule;

    iput-object p2, p0, Lgc2;->b:Ljava/lang/String;

    iput p3, p0, Lgc2;->c:I

    iput p4, p0, Lgc2;->d:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lgc2;->c:I

    iget v1, p0, Lgc2;->d:I

    iget-object v2, p0, Lgc2;->a:Lcom/facebook/react/modules/toast/ToastModule;

    iget-object v3, p0, Lgc2;->b:Ljava/lang/String;

    invoke-static {v2, v3, v0, v1}, Lcom/facebook/react/modules/toast/ToastModule;->b(Lcom/facebook/react/modules/toast/ToastModule;Ljava/lang/String;II)V

    return-void
.end method
