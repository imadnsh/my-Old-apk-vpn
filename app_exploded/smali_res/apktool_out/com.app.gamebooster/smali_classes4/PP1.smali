.class public final LPP1;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LOP1;


# instance fields
.field public final synthetic a:LEI0;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    check-cast p1, LEI0;

    iput-object p1, p0, LPP1;->a:LEI0;

    invoke-direct {p0}, Lg11;-><init>()V

    return-void
.end method


# virtual methods
.method public final J(LYP1;)V
    .locals 1

    iget-object v0, p0, LPP1;->a:LEI0;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
