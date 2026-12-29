.class public final Lts1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV31;
.implements LSG;


# instance fields
.field public final synthetic a:LV31;

.field public final b:LHG;


# direct methods
.method public constructor <init>(LV31;LHG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lts1;->a:LV31;

    iput-object p2, p0, Lts1;->b:LHG;

    return-void
.end method


# virtual methods
.method public final getCoroutineContext()LHG;
    .locals 1

    iget-object v0, p0, Lts1;->b:LHG;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lts1;->a:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final setValue(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lts1;->a:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method
