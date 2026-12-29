.class public final Llc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQl1;


# instance fields
.field public final a:LOl1;


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Llc;->a:LOl1;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 0

    return-object p0
.end method
