.class public final Lcom/facebook/react/module/model/ReactModuleInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Z

.field public final d:Z

.field public final e:Z

.field public final f:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/module/model/ReactModuleInfo;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/facebook/react/module/model/ReactModuleInfo;->b:Ljava/lang/String;

    iput-boolean p3, p0, Lcom/facebook/react/module/model/ReactModuleInfo;->c:Z

    iput-boolean p4, p0, Lcom/facebook/react/module/model/ReactModuleInfo;->d:Z

    iput-boolean p5, p0, Lcom/facebook/react/module/model/ReactModuleInfo;->e:Z

    iput-boolean p6, p0, Lcom/facebook/react/module/model/ReactModuleInfo;->f:Z

    return-void
.end method
