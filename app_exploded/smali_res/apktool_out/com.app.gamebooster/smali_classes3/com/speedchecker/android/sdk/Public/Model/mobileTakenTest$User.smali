.class public Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "User"
.end annotation


# instance fields
.field public Client:Lcom/speedchecker/android/sdk/Public/Model/Client;

.field public Id:Ljava/lang/Integer;

.field public Location:Lcom/speedchecker/android/sdk/Public/Model/Location;

.field final synthetic this$0:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;


# direct methods
.method public constructor <init>(Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;Ljava/lang/Integer;Lcom/speedchecker/android/sdk/Public/Model/Client;Lcom/speedchecker/android/sdk/Public/Model/Location;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;->this$0:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;->Id:Ljava/lang/Integer;

    iput-object p3, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;->Client:Lcom/speedchecker/android/sdk/Public/Model/Client;

    iput-object p4, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;->Location:Lcom/speedchecker/android/sdk/Public/Model/Location;

    return-void
.end method
