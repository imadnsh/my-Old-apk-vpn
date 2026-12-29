.class public final LKm;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:LSe2;


# direct methods
.method public constructor <init>(LSe2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LKm;->a:Ljava/util/ArrayList;

    iput-object p1, p0, LKm;->b:LSe2;

    return-void
.end method
