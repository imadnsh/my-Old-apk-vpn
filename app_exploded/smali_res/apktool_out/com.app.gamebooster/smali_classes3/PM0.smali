.class public final LPM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEl2;


# instance fields
.field public final a:Lv42;


# direct methods
.method public constructor <init>(Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LPM0;->a:Lv42;

    return-void
.end method


# virtual methods
.method public final a(Lsn1;)Ljava/lang/Object;
    .locals 0

    iget-object p1, p0, LPM0;->a:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
