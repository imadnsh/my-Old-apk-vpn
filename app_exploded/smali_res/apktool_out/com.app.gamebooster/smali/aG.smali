.class public final LaG;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LOP1;


# instance fields
.field public a:Z

.field public final b:Z

.field public c:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(ZZLkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-boolean p1, p0, LaG;->a:Z

    iput-boolean p2, p0, LaG;->b:Z

    iput-object p3, p0, LaG;->c:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final J(LYP1;)V
    .locals 1

    iget-object v0, p0, LaG;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final q0()Z
    .locals 1

    iget-boolean v0, p0, LaG;->a:Z

    return v0
.end method

.method public final t()Z
    .locals 1

    iget-boolean v0, p0, LaG;->b:Z

    return v0
.end method
