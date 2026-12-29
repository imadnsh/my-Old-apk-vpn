.class public final synthetic LlM1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN20;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/Executor;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:LsD;

.field public final synthetic d:Landroidx/work/impl/WorkDatabase;


# direct methods
.method public synthetic constructor <init>(LDQ1;Ljava/util/List;LsD;Landroidx/work/impl/WorkDatabase;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlM1;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LlM1;->b:Ljava/util/List;

    iput-object p3, p0, LlM1;->c:LsD;

    iput-object p4, p0, LlM1;->d:Landroidx/work/impl/WorkDatabase;

    return-void
.end method


# virtual methods
.method public final a(LTu2;Z)V
    .locals 6

    new-instance v0, LV5;

    const/16 v5, 0x12

    iget-object v1, p0, LlM1;->b:Ljava/util/List;

    iget-object v3, p0, LlM1;->c:LsD;

    iget-object v4, p0, LlM1;->d:Landroidx/work/impl/WorkDatabase;

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p1, p0, LlM1;->a:Ljava/util/concurrent/Executor;

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
