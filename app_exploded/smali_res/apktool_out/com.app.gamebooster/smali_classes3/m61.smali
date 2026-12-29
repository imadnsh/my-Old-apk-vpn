.class public final synthetic Lm61;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;

.field public final synthetic b:LGz1;

.field public final synthetic c:Lcom/facebook/react/bridge/ReactContext;

.field public final synthetic d:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic e:LA62;

.field public final synthetic f:LjA1;

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;LGz1;Lcom/facebook/react/bridge/ReactContext;Ljava/util/concurrent/atomic/AtomicBoolean;LA62;LjA1;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm61;->a:Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;

    iput-object p2, p0, Lm61;->b:LGz1;

    iput-object p3, p0, Lm61;->c:Lcom/facebook/react/bridge/ReactContext;

    iput-object p4, p0, Lm61;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p5, p0, Lm61;->e:LA62;

    iput-object p6, p0, Lm61;->f:LjA1;

    iput-boolean p7, p0, Lm61;->g:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget-object v5, p0, Lm61;->f:LjA1;

    iget-boolean v6, p0, Lm61;->g:Z

    iget-object v0, p0, Lm61;->a:Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;

    iget-object v1, p0, Lm61;->b:LGz1;

    iget-object v2, p0, Lm61;->c:Lcom/facebook/react/bridge/ReactContext;

    iget-object v3, p0, Lm61;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v4, p0, Lm61;->e:LA62;

    invoke-static/range {v0 .. v6}, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;->a(Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;LGz1;Lcom/facebook/react/bridge/ReactContext;Ljava/util/concurrent/atomic/AtomicBoolean;LA62;LjA1;Z)V

    return-void
.end method
